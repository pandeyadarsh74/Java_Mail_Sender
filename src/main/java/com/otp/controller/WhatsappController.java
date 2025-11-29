package com.otp.controller;

import org.springframework.web.bind.annotation.*;

import com.otp.entity.WhatsappMessage;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/whatsapp")
public class WhatsappController {

    // Thread-safe list for demo purposes
    private final List<WhatsappMessage> messages = new CopyOnWriteArrayList<>();

    // Receive message (from Baileys)
    @PostMapping("/message")
    public String receiveMessage(@RequestBody WhatsappMessage message) {
        messages.add(message);
        System.out.println("[" + message.getDirection() + "] From: " + message.getFrom() + " Msg: " + message.getText());
        return "Received";
    }

    // Get all messages
    @GetMapping("/messages")
    public List<WhatsappMessage> getMessages() {
        return messages;
    }
}
