package com.chatconnect.ChatConnect.repository;

import com.chatconnect.ChatConnect.model.ChatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatRepository extends JpaRepository<ChatEntity, Long> {

    @Query("""
        SELECT c FROM ChatEntity c
        WHERE (c.sender = :user1 AND c.receiver = :user2)
           OR (c.sender = :user2 AND c.receiver = :user1)
        ORDER BY c.id ASC
    """)
    List<ChatEntity> findConversation(
            @Param("user1") String user1,
            @Param("user2") String user2
    );

}