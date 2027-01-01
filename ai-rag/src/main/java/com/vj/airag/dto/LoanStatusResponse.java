package com.vj.airag.dto;


public record LoanStatusResponse (
    String applicationId,
    String status,
    String message
){
}
