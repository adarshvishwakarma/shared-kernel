package com.pfms.shared.kernel.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Builder
public class ExpenseDto {
    private UUID expenseId;
    private UUID userId;
    private BigDecimal amount;
    private String currency;
    private String category;
    private String description;
    private OffsetDateTime transactionDate;
}
