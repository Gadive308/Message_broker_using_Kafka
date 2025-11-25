package org.example.prod_springboot;

import org.example.prod_springboot.MessageDto;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/producer")
public class ProducerController {

    private final ProducerService producerService;

    @PostMapping("/send")
    public String send(@RequestBody MessageDto message) {
        producerService.send(message);
        return "Message sent!";
    }
}
