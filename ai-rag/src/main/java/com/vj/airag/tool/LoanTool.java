package com.vj.airag.tool;


import com.vj.airag.dto.LoanStatusResponse;
import com.vj.airag.service.LoanService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;


@Component
public class LoanTool {

    private final LoanService loanService;
    private static final Logger log = LoggerFactory.getLogger(LoanTool.class);

    public LoanTool(LoanService loanService){
        this.loanService = loanService;
    }

    @Tool(description = "Get current loan application status using application id")
    public LoanStatusResponse getLoanStatus(
            @ToolParam(description = "loan application id") String applicationId){
        log.info("Tool selected by the model");
        log.info("applicationId={}",applicationId);

        return loanService.getLoanStatus(applicationId);
    }
}
