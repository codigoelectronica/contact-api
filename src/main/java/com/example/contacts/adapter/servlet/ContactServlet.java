package com.example.contacts.adapter.servlet;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import com.example.contacts.application.ContactService;
import com.example.contacts.domain.Contact;
import com.example.contacts.infrastructure.repository.InMemoryContactRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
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

        String path = request.getPathInfo();

        if (path == null || path.equals("/")) {

            List<Contact> contacts = contactService.findAll();
            objectMapper.writeValue(response.getWriter(), contacts);

            return;
        }

        Long id = Long.valueOf(path.substring(1));
        Optional<Contact> contact = contactService.findById(id);
        if (contact.isPresent()) {

            objectMapper.writeValue(
                    response.getWriter(),
                    contact.get());
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }

    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        try {
            Contact contact = objectMapper.readValue(
                    request.getReader(),
                    Contact.class);

            Contact created = contactService.create(contact);

            response.setStatus(HttpServletResponse.SC_CREATED);

            response.setContentType("application/json");

            objectMapper.writeValue(
                    response.getWriter(),
                    created);
        } catch (JsonProcessingException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "JSON inválido");
        }
    }

    @Override
    protected void doPut(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String path = request.getPathInfo();

        if (path == null || path.equals("/")) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Debe indicar un ID.");

            return;
        }

        Long id;

        try {

            id = Long.parseLong(path.substring(1));

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "ID inválido");

            return;
        }

        Contact contact;

        try {

            contact = objectMapper.readValue(
                    request.getReader(),
                    Contact.class);

        } catch (Exception e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "JSON inválido");

            return;
        }

        contact.setId(id);

        Contact updated = contactService.update(contact);

        if (updated == null) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Contacto no encontrado");

            return;
        }

        response.setContentType("application/json");

        objectMapper.writeValue(
                response.getWriter(),
                updated.getId());

    }

    @Override
    protected void doDelete(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        Long id = this.getId(request);

        if (id == null) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "ID inválido");

            return;
        }

        boolean deleted = contactService.delete(id);

        if (!deleted) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Contacto no encontrado");

            return;

        }

        response.setStatus(HttpServletResponse.SC_NO_CONTENT);

    }

    private Long getId(HttpServletRequest request) {

        String path = request.getPathInfo();

        if (path == null || path.equals("/")) {
            return null;
        }

        try {
            return Long.parseLong(path.substring(1));
        } catch (NumberFormatException e) {
            return null;
        }

    }

    @Override
    public void destroy() {
        System.out.println("ContactServlet destruido");
    }

}
