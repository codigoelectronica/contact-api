package com.example.contacts.application;

import com.example.contacts.domain.Contact;
import com.example.contacts.domain.ContactRepository;

import java.util.List;
import java.util.Optional;

public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public List<Contact> findAll() {
        return repository.findAll();
    }

    public Optional<Contact> findById(Long id) {
        return repository.findById(id);
    }

    public Contact create(Contact contact) {
        return repository.save(contact);
    }

    public Contact update(Contact contact) {
        return repository.update(contact);
    }

    public boolean delete(Long id) {
        return repository.delete(id);
    }
}
