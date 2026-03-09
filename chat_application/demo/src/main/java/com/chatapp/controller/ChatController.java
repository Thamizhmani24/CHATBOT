package com.chatapp.controller;

import com.chatapp.model.chatMessage;
import com.chatapp.repository.chatRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final chatRepository repository;

    @MessageMapping("/sendMessage")
    public void sendMessage(@Payload chatMessage message) {

        log.info("Received message: {}", message);

        if (message == null) {
            log.warn("Received null message payload");
            return;
        }

        if (!StringUtils.hasText(message.getUsername()) ||
                !StringUtils.hasText(message.getRoom())) {
            log.warn("Invalid payload. username='{}', room='{}'",
                    message.getUsername(), message.getRoom());
            return;
        }

        repository.save(message);

        messagingTemplate.convertAndSend(
                "/topic/room/" + message.getRoom(),
                message
        );
    }
}
