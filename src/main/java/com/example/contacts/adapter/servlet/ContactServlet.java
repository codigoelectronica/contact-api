package com.example.contacts.adapter.servlet;

import java.io.IOException;
import java.util.List;

import com.example.contacts.application.ContactService;
import com.example.contacts.domain.Contact;
import com.example.contacts.infrastructure.repository.InMemoryContactRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ContactServlet extends HttpServlet {

    private ContactService contactService;
    private ObjectMapper objectMapper;

    @Override
    public void init() {
        System.out.println("Aplicación inicializada");

        InMemoryContactRepository repository = new InMemoryContactRepository();

        contactService = new ContactService(repository);
        objectMapper = new ObjectMapper();

        repository.save(new Contact(
                1L,
                "Oscar",
                "oscar@email.com",
                "3001111111"));

        repository.save(new Contact(
                2L,
                "Ana",
                "ana@email.com",
                "3002222222"));

        repository.save(new Contact(
                3L,
                "Pedro",
                "pedro@email.com",
                "3003333333"));

    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        List<Contact> contacts = contactService.findAll();

        objectMapper.writeValue(response.getWriter(), contacts);

    }

    @Override
    public void destroy() {
        System.out.println("ContactServlet destruido");
    }

}
