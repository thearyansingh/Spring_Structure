package com.project.journal.Controller;

import com.project.journal.entity.JournalEntry;
import com.project.journal.services.JournalEntryServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {
    @Autowired
    private JournalEntryServices JournalEntryServices;


    public HashMap<Long,JournalEntry> journalEntries=new HashMap<>();

@GetMapping("/abc")
    public List<JournalEntry> getAll(){
return null;
    }
    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
        JournalEntryServices.saveEntry(myEntry);
   return true;
    }
    @GetMapping("/id/{myId}")
    public JournalEntry getElementById(@PathVariable Long myId)
    {
       return null;
    }
    @PutMapping("/update/{myId}")
    public JournalEntry updateEntry(@PathVariable long id,@RequestBody JournalEntry myEntry){
    return null;
    }
    @DeleteMapping("/deleteEntry/{id}")
    public JournalEntry DeleteEntry(@PathVariable long id){

    return null;
    }



}
