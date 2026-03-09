package com.chatapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chatapp.model.chatMessage;

public interface chatRepository extends JpaRepository<chatMessage, Long> {
}