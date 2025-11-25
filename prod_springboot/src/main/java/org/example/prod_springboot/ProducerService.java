package org.example.prod_springboot;

import org.example.prod_springboot.MessageDto;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProducerService {

    private final KafkaTemplate<String, MessageDto> kafkaTemplate;

    public void send(MessageDto msg) {
        kafkaTemplate.send("demo-topic", msg);
        System.out.println("Sent: " + msg);
    }
}
