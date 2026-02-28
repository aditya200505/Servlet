package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        out.println("<html><body>");
        out.println("<h2>Login Result</h2>");

        if (isEmpty(username) || isEmpty(password)) {
            out.println("<p style='color:red;'>Username and Password are required.</p>");
        } else {
            out.println("Welcome, <b>" + username + "</b>!");
        }

        out.println("</body></html>");
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
