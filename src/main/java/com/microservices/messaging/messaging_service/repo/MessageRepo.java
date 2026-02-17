package com.microservices.messaging.messaging_service.repo;

import com.microservices.messaging.messaging_service.dto.ChatUserView;
import com.microservices.messaging.messaging_service.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepo extends JpaRepository<Message, Long> {

    @Query(value = """
            SELECT CASE when sender = :username THEN receiver ELSE sender END AS other_user, MAX(`timestamp`) as last_msg_time from messages where sender = :username or  receiver = :username group by other_user order by last_msg_time desc
            """, nativeQuery = true)
    List<ChatUserView> findChatUsersWithLastMessageTime(@Param("username") String username);

    List<Message> findBySenderInAndReceiverInOrderByTimestampAsc(List<String> senders, List<String> receivers);

    List<Message> findBySenderOrReceiverOrderByTimestampDesc(String username, String username1);
}