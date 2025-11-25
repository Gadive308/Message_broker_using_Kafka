package org.example.consumer_springboot_;

import org.example.consumer_springboot_.MessageDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    @KafkaListener(topics = "demo-topic", groupId = "group-1")
    public void receive(MessageDto message) {
        System.out.println("Received: " + message);
    }
}
