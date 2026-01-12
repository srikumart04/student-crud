package com.example.studentcrud.kafka;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class studentProducer {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String message) {
        kafkaTemplate.send("student_topic", message).whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println(" [PRODUCER] Sent message successfully: " + message);
            } else {
                System.err.println(" [PRODUCER] Failed to send message: " + ex.getMessage());
            }
        });
    }
}
