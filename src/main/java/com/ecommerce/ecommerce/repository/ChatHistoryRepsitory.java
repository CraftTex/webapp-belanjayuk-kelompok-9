package com.ecommerce.ecommerce.repository;
import com.ecommerce.ecommerce.model.ChatHistory;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ChatHistoryRepsitory extends JpaRepository<ChatHistory,Long> {
    @Query("SELECT k FROM ChatHistory k WHERE k.idUser = :idUser")
    Optional<ChatHistory> findByIdUser(@Param("idUser") long idUser);
}