package com.example.contacts.adapter.servlet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

import java.io.BufferedReader;
import java.io.StringReader;
import java.io.PrintWriter;
import java.io.StringWriter;

import org.junit.Before;
import org.junit.Test;

import com.example.contacts.domain.Contact;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ContactServletTest {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private ContactServlet servlet;

    @Before
    public void setUp() {
        servlet = new ContactServlet();
        servlet.init();
    }

    @Test
    public void doGetWithRootPathReturnsAllContactsAsJson() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        StringWriter responseBody = new StringWriter();

        when(request.getPathInfo()).thenReturn("/");
        when(response.getWriter()).thenReturn(new PrintWriter(responseBody));

        servlet.doGet(request, response);

        verify(response).setContentType("application/json");
        verify(response).setCharacterEncoding("UTF-8");

        Contact[] contacts = objectMapper.readValue(responseBody.toString(), Contact[].class);
        assertEquals(3, contacts.length);
        assertEquals(Long.valueOf(1L), contacts[0].getId());
        assertEquals("Oscar", contacts[0].getName());
    }

    @Test
    public void doGetWithIdPathReturnsSingleContactAsJson() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        StringWriter responseBody = new StringWriter();

        when(request.getPathInfo()).thenReturn("/2");
        when(response.getWriter()).thenReturn(new PrintWriter(responseBody));

        servlet.doGet(request, response);

        Contact contact = objectMapper.readValue(responseBody.toString(), Contact.class);
        assertEquals(Long.valueOf(2L), contact.getId());
        assertEquals("Ana", contact.getName());
        assertTrue(contact.getEmail().contains("ana"));
    }

    @Test
    public void doGetWithUnknownIdReturnsNotFound() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        when(request.getPathInfo()).thenReturn("/999");

        servlet.doGet(request, response);

        verify(response).setStatus(HttpServletResponse.SC_NOT_FOUND);
        verify(response, never()).getWriter();
    }

    @Test
    public void doPostWithValidJsonCreatesContactAndReturnsCreated() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        StringWriter responseBody = new StringWriter();

        String requestBody = "{\"id\":10,\"name\":\"Laura\",\"email\":\"laura@email.com\",\"phone\":\"3004444444\"}";

        when(request.getReader()).thenReturn(new BufferedReader(new StringReader(requestBody)));
        when(response.getWriter()).thenReturn(new PrintWriter(responseBody));

        servlet.doPost(request, response);

        verify(response).setStatus(HttpServletResponse.SC_CREATED);
        verify(response).setContentType("application/json");

        Contact created = objectMapper.readValue(responseBody.toString(), Contact.class);
        assertEquals(Long.valueOf(10L), created.getId());
        assertEquals("Laura", created.getName());
        assertEquals("laura@email.com", created.getEmail());
        assertEquals("3004444444", created.getPhone());
    }

    @Test
    public void doPutWithValidPathAndJsonUpdatesContactAndReturnsId() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        StringWriter responseBody = new StringWriter();

        String requestBody = "{\"id\":999,\"name\":\"Ana Actualizada\",\"email\":\"ana.actualizada@email.com\",\"phone\":\"3010000000\"}";

        when(request.getPathInfo()).thenReturn("/2");
        when(request.getReader()).thenReturn(new BufferedReader(new StringReader(requestBody)));
        when(response.getWriter()).thenReturn(new PrintWriter(responseBody));

        servlet.doPut(request, response);

        verify(response).setContentType("application/json");

        Long updatedId = objectMapper.readValue(responseBody.toString(), Long.class);
        assertEquals(Long.valueOf(2L), updatedId);
    }

    @Test
    public void doDeleteWithExistingIdReturnsNoContent() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        when(request.getPathInfo()).thenReturn("/3");

        servlet.doDelete(request, response);

        verify(response).setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
