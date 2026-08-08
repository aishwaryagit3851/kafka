package com.bankapp.kafka.consumer;

import com.bankapp.kafka.event.TransferCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @RetryableTopic(
            attempts = "3"
    )
    @KafkaListener(
            topics = "transfer-completed",
            groupId = "notification-service"
    )
    public void consume(TransferCompletedEvent event) {

        System.out.println(
                "Notification Consumer received: " + event
        );

        // Simulate failure
        throw new RuntimeException(
                "Notification service failed!"
        );
    }
}