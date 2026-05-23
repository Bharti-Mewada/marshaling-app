package com.converter.marshaling.service;


import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @KafkaListener(
            topics = "customer-topic",
            groupId = "marshal-group"
    )
    public void consume(String message){

        System.out.println("====================================");
        System.out.println("Received From Kafka");
        System.out.println(message);

        // Send to RabbitMQ Queue
        rabbitTemplate.convertAndSend(
                "address-queue",
                message
        );

        System.out.println("Sent To RabbitMQ Queue");
        System.out.println("====================================");
    }
}
