package com.example.studentcrud.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class studentConsumer {

    @KafkaListener(topics = "student_topic", groupId = "sri-kumar-group-v1")
    public void consume(String message) {
        System.out.println("Received Message from Kafka: " + message);
    }
}
