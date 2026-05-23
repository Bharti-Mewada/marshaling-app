package com.converter.marshaling.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Queue addressQueue(){
        return new Queue("address-queue", true);
    }
}
