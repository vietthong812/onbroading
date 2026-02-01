package com.example.journal_service.controller;

import com.example.journal_service.entity.JournalCreateEntity;
import com.example.journal_service.entity.JournalEntity;
import com.example.journal_service.service.JournalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journals")
@Tag(name = "Journal Entry Controller", description = "APIs for managing journal entries")
public class JournalController {

    @Autowired
    private JournalService journalEntryService;

    @Operation(summary = "Get all journal entries", description = "Retrieves all journal entries")
    @ApiResponse(responseCode = "200", description = "Journal entries retrieved successfully")
    @GetMapping
    public ResponseEntity<List<?>> getAllJournal(){
        List<?> journalEntries = journalEntryService.getAllJournal();
        return new ResponseEntity<>(journalEntries, HttpStatus.OK);
    }

    //create journal
    @Operation(summary = "Create a new journal entry", description = "Creates and saves a new journal entry")
    @PostMapping("/{username}")
    public ResponseEntity<?> createJournal(@RequestBody JournalCreateEntity newJournal, @PathVariable String username){
        try{
            JournalEntity journal=journalEntryService.saveJournal(newJournal,username);
            return new ResponseEntity<>(journal,HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }

    }
    //delete journal
    @Operation(summary = "Delete a journal entry by id", description = "Deletes a specific journal entry by its id")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJournal(@PathVariable String id){
        try{
            journalEntryService.deleteJournalById(id);
            return new ResponseEntity<>("Journal deleted successfully",HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }

    }
    //update journal
    @Operation(summary = "Update a journal entry by id", description = "Updates a specific journal entry by its id")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateJournal(@PathVariable String id, @RequestBody JournalCreateEntity updatedJournal){
        try{
            JournalEntity journal=journalEntryService.updateJournalById(id,updatedJournal);
            return new ResponseEntity<>(journal,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }

    }
    //get journal by username
    @Operation(summary = "Get journal entries by username", description = "Retrieves journal entries associated with the specified username")
    @GetMapping("/user/{username}")
    public ResponseEntity<List<?>> getJournalByUsername(@PathVariable String username){
        List<?> journalEntries = journalEntryService.getJournalByUsername(username);
        return new ResponseEntity<>(journalEntries, HttpStatus.OK);
    }
    //get journal by title
    @Operation(summary = "Get journal entries by title", description = "Retrieves journal entries associated with the specified title")
    @GetMapping("/title/{title}")
    public ResponseEntity<List<?>> getJournalByTitle(@PathVariable String title){
        List<?> journalEntries = journalEntryService.getJournalByTitle(title);
        return new ResponseEntity<>(journalEntries, HttpStatus.OK);
    }

    //delete journals by username
    @Operation(summary = "Delete journal entries by username", description = "Deletes journal entries associated with the specified username")
    @DeleteMapping("/user/{username}")
    public ResponseEntity<?> deleteJournalByUsername(@PathVariable String username){
        try{
            journalEntryService.deleteJournalByUsername(username);
            return new ResponseEntity<>("Journals deleted successfully",HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }

    }
}

