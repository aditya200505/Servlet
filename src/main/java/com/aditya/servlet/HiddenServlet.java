package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/hidden")
public class HiddenServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String userId = request.getParameter("userId");

        out.println("<html><body>");
        out.println("<h2>Hidden Field Result</h2>");
        out.println("Name: " + name + "<br>");
        out.println("User ID: " + userId);
        out.println("</body></html>");
    }
}