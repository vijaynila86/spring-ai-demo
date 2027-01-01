package com.vj.mcpserverhr.dto;

public record LeaveBalanceResponse(
        String employeeId,
        String leaveType,
        int remainingLeaves
){
}
