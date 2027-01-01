package com.vj.airag.service;


import com.vj.airag.dto.LoanStatusResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class LoanService {
    private final Map<String, LoanStatusResponse> loanDB = Map.of(
        "APP123", new LoanStatusResponse (
                "APP123",
                "UNDER_REVIEW",
                "Your loan application is currently under review by the credit team"
        ),
        "APP456", new LoanStatusResponse(
              "APP456",
             "APPROVED",
             "Your loan application has been approved"

        )
    );

    public LoanStatusResponse getLoanStatus(String applicationId) {
        return loanDB.getOrDefault(applicationId,
                new LoanStatusResponse(applicationId,
                        "NOT_FOUND",
                        "No loan application found for this application id"));
    }
}
