package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String comments = request.getParameter("comments");

        out.println("<html><body>");
        out.println("<h2>Feedback Submitted</h2>");
        out.println("<p>Thank you, <b>" + safe(name) + "</b>.</p>");
        out.println("<p><b>Comments:</b> " + safe(comments) + "</p>");
        out.println("</body></html>");
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
