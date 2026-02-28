package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/common")
public class CommonServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String city = request.getParameter("city");

        out.println("<html><body>");
        out.println("<h2>Common Servlet Result</h2>");
        out.println("<p><b>Method:</b> " + request.getMethod() + "</p>");
        out.println("<p><b>Name:</b> " + safe(name) + "</p>");
        out.println("<p><b>City:</b> " + safe(city) + "</p>");
        out.println("</body></html>");
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
