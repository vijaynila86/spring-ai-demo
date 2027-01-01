package com.vj.airag.service;


import com.vj.airag.config.RagConfig;
import com.vj.airag.dto.ChatResponse;
import com.vj.airag.dto.SourceResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RagChatService {

    private static final Logger log = LoggerFactory.getLogger(RagChatService.class);

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final RagConfig ragConfig;

    public RagChatService(ChatClient.Builder chatClientBuilder, RagConfig ragConfig, VectorStore vectorStore){
        this.chatClient = chatClientBuilder.defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore).build()).build();
        this.vectorStore = vectorStore;
        this.ragConfig = ragConfig;
    }

    public ChatResponse askQuestion(String question){
        log.info("User Question: {}", question);

        List<Document> releventDocuments = retrieveRelevantDocuments(question);
        String context = buildContext(releventDocuments);
        String answer = generateAnswer(question, context);

        List<SourceResponse> sources = buildSources(releventDocuments);

        return new ChatResponse(answer, sources);
    }

    private List<Document> retrieveRelevantDocuments(String question) {

        SearchRequest searchRequest = SearchRequest.builder()
                .query(question)
                .topK(ragConfig.topK())
                .similarityThreshold(ragConfig.similarityThreshold())
                .build();

        List<Document> documents = vectorStore.similaritySearch(searchRequest);

        log.info("Retrieved {} documents", documents.size());

        return documents;
    }

    private String buildContext(List<Document> relevantDocuments) {

        if(relevantDocuments == null || relevantDocuments.isEmpty())
            return "No relevant context found.";

        String context = relevantDocuments.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n---\n\n"));
        log.info("Generated Context:\n{}",context);

        return context;
    }

    private String generateAnswer(String question, String context) {
        PromptTemplate promptTemplate = new PromptTemplate(
                """
                        Context:
                        {context}
                        
                        User Question:
                        {question}
                """);
        String prompt = promptTemplate.render(Map.of(
                "context",context,
                "question",question
        ));

        log.info("Prompt sent to LLM:\n{}", prompt);

        return chatClient.
                prompt()
                .system("""
                You are an HR policy assistant.
                
                Your job is to answer employee questions using only the provided company policy context.
               
                Rules:
                1. Use only the context provided below.
                2. Do not use outside knowledge.
                3. If the context does not contain the answer, say:
                 "I could not find this information in the company policy document."
                4. Keep the answer short, clear, and helpful.
                5. Mention the exact limit or condition if it is present in the context.
                """)
                .user(prompt)
                .call()
                .content();
    }

    private List<SourceResponse> buildSources(List<Document> relevantDocuments) {

        if(relevantDocuments == null || relevantDocuments.isEmpty())
            return List.of();

        return relevantDocuments.stream()
                .map(document -> new SourceResponse(
                            String.valueOf(document.getMetadata().getOrDefault("source", "unknown")),
                            String.valueOf(document.getMetadata().getOrDefault("page_number", "unknown")),
                            trim(document.getText())
                    ))
                .toList();
    }

    private String trim(String text){
        return text == null ? "" : (text.length() <= 300) ? text : text.substring(0, 300) + "...";
    }


}
