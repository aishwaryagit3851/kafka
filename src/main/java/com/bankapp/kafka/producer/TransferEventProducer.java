package com.bankapp.kafka.producer;

import com.bankapp.kafka.config.KafkaConfig;
import com.bankapp.kafka.event.TransferCompletedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TransferEventProducer {

    private final KafkaTemplate<String, TransferCompletedEvent> kafkaTemplate;

    public TransferEventProducer(
            KafkaTemplate<String, TransferCompletedEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishTransferCompletedEvent(
            TransferCompletedEvent event) {

        kafkaTemplate.send(
                KafkaConfig.TRANSFER_TOPIC,
                event.getTransactionId().toString(),
                event
        );

        System.out.println(
                "Published TransferCompletedEvent: " + event
        );
    }
}