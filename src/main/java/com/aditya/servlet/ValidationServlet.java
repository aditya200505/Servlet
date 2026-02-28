package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/validate")
public class ValidationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        boolean hasError = isEmpty(name) || isEmpty(email);

        out.println("<html><body>");
        out.println("<h2>Validation Result</h2>");

        if (hasError) {
            out.println("<p style='color:red;'>All fields are required.</p>");
        } else {
            out.println("<p>Submitted successfully.</p>");
            out.println("<p><b>Name:</b> " + name + "</p>");
            out.println("<p><b>Email:</b> " + email + "</p>");
        }

        out.println("</body></html>");
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
