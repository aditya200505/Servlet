package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/hobbies")
public class HobbiesServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String[] hobbies = request.getParameterValues("hobbies");

        out.println("<html><body>");
        out.println("<h2>Selected Hobbies</h2>");

        if (hobbies == null || hobbies.length == 0) {
            out.println("<p>No hobbies selected.</p>");
        } else {
            out.println("<ul>");
            for (String hobby : hobbies) {
                out.println("<li>" + hobby + "</li>");
            }
            out.println("</ul>");
        }

        out.println("</body></html>");
    }
}
