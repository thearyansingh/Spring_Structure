package com.project.journal.services;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.project.journal.Repository.Journal_Interface;
import com.project.journal.entity.JournalEntry;

// In Spring Framework, @Component is an annotation used to mark a class as a Spring bean
@Component
public class JournalEntryServices {

// @Autowired is an annotation in Spring used for Dependency Injection (DI).
// It tells Spring:👉 “Find a matching bean (object) in the Spring container and inject it here automatically.”
// This way, you don’t need to create objects manually using new.
       @Autowired
private Journal_Interface JournalEntryRepository; 


    public  void saveEntry(JournalEntry journalEntry){
        JournalEntryRepository.save(journalEntry);
        // save is an iterface of MongoRepository to save the data in the MongoDatabase
    }
}


// so here i'm injecting Repository
// flow of work
// controller---->Services---->repository


// let me explain the flow 
// 1- injecting the Journal_Interface repository 
// 2-to save the entity or pojo class just like a schema 
// we take the  entries data from the Journal_Entry in the contructor
// 3- then to save the entries   .save is used to save the entry in the Repository