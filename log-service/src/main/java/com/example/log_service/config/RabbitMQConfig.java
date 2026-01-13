package com.example.log_service.config;

import org.springframework.amqp.core.Queue; // ADICIONE ESTE IMPORT
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue queue() {
        // Isso garante que a fila exista assim que o log-service subir
        return new Queue("login_logs_queue", true);
    }

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}