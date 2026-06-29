package by.melnik.notification_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic orderStatusTopic(
            @Value("${app.kafka.order-status-topic.name}") String topicName,
            @Value("${app.kafka.order-status-topic.partitions}") int partitions
    ) {
        return TopicBuilder.name(topicName)
                .partitions(partitions)
                .build();
    }
}
