package com.example.contacts.infrastructure.repository;

import com.example.contacts.domain.Contact;
import com.example.contacts.domain.ContactRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryContactRepository implements ContactRepository {

    private List<Contact> contacts = new ArrayList<>();

    @Override
    public List<Contact> findAll() {
        return contacts;
    }

    @Override
    public Optional<Contact> findById(Long id) {
        return contacts.stream().filter(contact -> contact.getId().equals(id)).findFirst();
    }

    @Override
    public Contact save(Contact contact) {
        contacts.add(contact);
        return contact;
    }

    @Override
    public Contact update(Contact contact) {
        delete(contact.getId());
        contacts.add(contact);
        return contact;
    }

    @Override
    public boolean delete(Long id) {
        return contacts.removeIf(contact -> contact.getId().equals(id));
    }
}
