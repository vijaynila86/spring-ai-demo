package com.vj.airag.controller;

import com.vj.airag.service.DocumentIngestionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DocumentIngestionController {

    private final DocumentIngestionService documentIngestionService;

    public DocumentIngestionController (DocumentIngestionService documentIngestionService){
        this.documentIngestionService = documentIngestionService;
    }

    @PostMapping("/api/documents/ingest")
    public String ingestDocument(){
       return documentIngestionService.ingestLeavePolicy();
    }
}
