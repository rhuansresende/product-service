package br.com.logica.desenvolvimento.product_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Value("${kafka.topic.partitions}")
    private short partitions;

    @Value("${kafka.topic.replication}")
    private short replication;

    @Bean
    public NewTopic productCreatedTopic() {
        return TopicBuilder
                .name("product-created")
                .partitions(partitions)
                .replicas(replication)
                .build();
    }
}
