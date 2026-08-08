package com.bankapp.kafka.consumer;


import com.bankapp.kafka.event.TransferCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AuditConsumer {

    @KafkaListener(
            topics = "transfer-completed",
            groupId = "audit-service"
    )
    public void consume(TransferCompletedEvent event) {

        System.out.println(
                "AUDIT: Transfer completed: " + event
        );
    }
}