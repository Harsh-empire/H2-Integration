package com.h2integration.midascore.messaging;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransactionMessage(
        @NotBlank String transactionId,
        @NotNull @Positive Long senderId,
        @NotNull @Positive Long recipientId,
        @NotNull @DecimalMin(value = "0.01") BigDecimal amount
) {
}
