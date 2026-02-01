package com.example.journal_service.repository;

import com.example.journal_service.entity.JournalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JournalRepository extends JpaRepository<JournalEntity, String> {
    List<JournalEntity> findByUserId(String id);

    List<?> findByTitleContainingIgnoreCase(String title);
}
