package com.bankapp.kafka.service;

import com.bankapp.kafka.dto.TransferRequestDto;
import com.bankapp.kafka.event.TransferCompletedEvent;
import com.bankapp.kafka.producer.TransferEventProducer;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class TransferService {

    private final Map<Long, BigDecimal> accounts = Map.of(
            1L, new BigDecimal("10000"),
            2L, new BigDecimal("5000"),
            3L, new BigDecimal("20000")
    );
    private final TransferEventProducer eventProducer;

    private final AtomicLong transactionIdGenerator =
            new AtomicLong(1000);

    public TransferService(TransferEventProducer eventProducer) {
        this.eventProducer = eventProducer;
    }
    public TransferCompletedEvent transfer(TransferRequestDto request) {
        Long fromAccountId = request.getFromAccountId();
        Long toAccountId = request.getToAccountId();
        BigDecimal amount = request.getAmount();

        if (!accounts.containsKey(fromAccountId)) {
            throw new RuntimeException(
                    "From account does not exist"
            );
        }

        if (!accounts.containsKey(toAccountId)) {
            throw new RuntimeException(
                    "To account does not exist"
            );
        }
        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new RuntimeException(
                    "Transfer amount must be greater than zero"
            );
        }

        BigDecimal sourceBalance = accounts.get(fromAccountId);

        if (sourceBalance.compareTo(amount) < 0) {
            throw new RuntimeException(
                    "Insufficient balance"
            );
        }
        Long transactionId =
                transactionIdGenerator.incrementAndGet();

        TransferCompletedEvent event =
                new TransferCompletedEvent(
                        transactionId,
                        fromAccountId,
                        toAccountId,
                        amount,
                        LocalDateTime.now()
                );

        eventProducer.publishTransferCompletedEvent(event);

        return event;
    }
}
