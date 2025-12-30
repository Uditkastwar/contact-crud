package com.example.contact_crud.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.contact_crud.entity.Contact;
import com.example.contact_crud.repository.ContactRepository;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    ContactRepository repo;

    @PostMapping
    public Contact addContact(@RequestBody Contact c) {
        return repo.save(c);
    }

    @GetMapping
    public List<Contact> getContacts() {
        return repo.findAll();
    }

    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Long id, @RequestBody Contact c) {
        Contact old = repo.findById(id).get();
        old.setName(c.getName());
        old.setPhone(c.getPhone());
        return repo.save(old);
    }

    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable Long id) {
        repo.deleteById(id);
        return "Contact Deleted";
    }
}
