package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @PostMapping
    public ResponseEntity<String> receiveEvent(@RequestBody String payload) {
        System.out.println("🔔 Webhook received payload:");
        System.out.println(payload);

        // You can parse it to JSON, log it, or trigger business logic
        return ResponseEntity.ok("Webhook received successfully");
    }
}

