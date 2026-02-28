package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/rectangle-area")
public class RectangleAreaServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        double length = parseDouble(request.getParameter("length"));
        double width = parseDouble(request.getParameter("width"));
        double area = length * width;

        out.println("<html><body>");
        out.println("<h2>Rectangle Area</h2>");
        out.println("Length: " + length + "<br>");
        out.println("Width: " + width + "<br>");
        out.println("Area: <b>" + area + "</b>");
        out.println("</body></html>");
    }

    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0;
        }
    }
}
