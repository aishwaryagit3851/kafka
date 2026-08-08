package com.bankapp.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaRetryTopic;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;


@EnableKafkaRetryTopic
@Configuration
public class KafkaConfig {

    public static final String TRANSFER_TOPIC = "transfer-completed";

    @Bean
    public NewTopic transferCompletedTopic() {
        return TopicBuilder
                .name(TRANSFER_TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }


    @Bean
    public ThreadPoolTaskScheduler taskScheduler() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(1);
        return scheduler;
    }
}
