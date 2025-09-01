package com.project.journal.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.project.journal.entity.JournalEntry;

public interface Journal_Interface extends MongoRepository<JournalEntry,String>{ 
 
}
//  <Pojo or entity,datatype namee>