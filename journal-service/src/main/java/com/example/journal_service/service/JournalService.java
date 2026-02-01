package com.example.journal_service.service;

import com.example.journal_service.entity.JournalCreateEntity;
import com.example.journal_service.entity.JournalEntity;
import com.example.journal_service.entity.UserDTO;
import com.example.journal_service.repository.JournalRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class JournalService {
    @Autowired
    private JournalRepository journalRepository;
    @Autowired
    private WebClient.Builder webClientBuilder;
    public UserDTO getUserInfo(String username) {
        return webClientBuilder.build()
                .get()
                .uri("http://user-service/users/{username}", username)
                .retrieve()
                .bodyToMono(UserDTO.class)
                .block();
    }
    public List<JournalEntity> getAllJournal() {
        return journalRepository.findAll();
    }

    public JournalEntity saveJournal(JournalCreateEntity newJournal, String username) {
        UserDTO user = getUserInfo(username);
        JournalEntity journal = JournalEntity.builder()
                .title(newJournal.getTitle())
                .content(newJournal.getContent())
                .createdAt(LocalDateTime.now())
                .userId(user.getId())
                .build();
        journalRepository.save(journal);
        return journal;

    }
    public void deleteJournalById(String id) {
        journalRepository.deleteById(id);
    }

    public JournalEntity updateJournalById(String id, JournalCreateEntity updatedJournal) {
        Optional<JournalEntity> optionalJournal = journalRepository.findById(id);
        if (optionalJournal.isPresent()) {
            JournalEntity journal = optionalJournal.get();
            journal.setTitle(updatedJournal.getTitle());
            journal.setContent(updatedJournal.getContent());
            journalRepository.save(journal);
            return journal;
        } else {
            throw new RuntimeException("Journal not found with id: " + id);
        }
    }

    public List<JournalEntity> getJournalByUsername(String username) {
        UserDTO user = getUserInfo(username);
        return journalRepository.findByUserId(user.getId());
    }

    public List<?> getJournalByTitle(String title) {
        return journalRepository.findByTitleContainingIgnoreCase(title);
    }

    public void deleteJournalByUsername(String username) {
        UserDTO user = getUserInfo(username);
        List<JournalEntity> journals = journalRepository.findByUserId(user.getId());
        journalRepository.deleteAll(journals);
    }
}
