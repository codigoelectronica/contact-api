package com.example.contacts.adapter.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ContactServlet extends HttpServlet {

    @Override
    public void init() {
        System.out.println("ContactServlet iniciado");
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        response.getWriter().write("Primer Servlet funcionando");

    }

    @Override
    public void destroy() {
        System.out.println("ContactServlet destruido");
    }

}
