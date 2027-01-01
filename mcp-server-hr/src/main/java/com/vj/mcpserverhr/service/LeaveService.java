package com.vj.mcpserverhr.service;

import com.vj.mcpserverhr.dto.LeaveApplicationResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class LeaveService {

    private final Logger log =
            LoggerFactory.getLogger(LeaveService.class);
    private Map<String, Integer> casualLeaveBalances = new HashMap<>(
            Map.of(
                    "EMP101", 12,
                    "EMP102", 15,
                    "EMP103", 10
            )
        );



    public int getRemainingCasualLeaves(String employeeId) {
        log.info("leave requested for employee {}", employeeId);
        if(!casualLeaveBalances.containsKey(employeeId))
            throw new RuntimeException("Employee Not Found");
        return casualLeaveBalances.get(employeeId);
    }

    public LeaveApplicationResult applyLeave(
            String employeeId,
            String leaveType,
            LocalDate startDate,
            LocalDate endDate,
            String reason
    ) {

        if (endDate.isBefore(startDate)) {
            log.info("error occurred");
            throw new IllegalArgumentException(
                    "End date cannot be before start date."
            );
        }

        int numberOfDays =
                Math.toIntExact(ChronoUnit.DAYS.between(startDate, endDate) + 1);
        casualLeaveBalances.computeIfPresent(employeeId, (k,currentValue)->currentValue - numberOfDays);

        log.info("leave requested for employee {}, for {} days", employeeId,numberOfDays);

        return new LeaveApplicationResult(
                UUID.randomUUID().toString(),
                employeeId,
                leaveType,
                startDate,
                endDate,
                numberOfDays,
                reason,
                "PENDING_MANAGER_APPROVAL"
        );
    }
}
