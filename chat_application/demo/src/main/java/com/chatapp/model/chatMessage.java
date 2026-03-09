package com.chatapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chat_message")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class chatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(length = 1000)
    private String content;

    private String room;

    private String type; // JOIN, CHAT, LEAVE
}