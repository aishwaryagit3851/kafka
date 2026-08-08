package com.bankapp.kafka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class TransferRequestDto {
    private Long fromAccountId;
    private Long toAccountId;
    private BigDecimal amount;
}
