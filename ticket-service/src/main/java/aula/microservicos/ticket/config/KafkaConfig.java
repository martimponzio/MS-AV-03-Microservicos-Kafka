package aula.microservicos.ticket.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    NewTopic topicoTecnico(@Value("${topic.chamado.tecnico}") String nome) {
        return TopicBuilder.name(nome)
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic topicoFinanceiro(@Value("${topic.chamado.financeiro}") String nome) {
        return TopicBuilder.name(nome)
                .partitions(1)
                .replicas(1)
                .build();
    }
}
