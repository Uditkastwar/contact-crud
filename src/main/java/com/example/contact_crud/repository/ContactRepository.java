package com.example.contact_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.contact_crud.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
