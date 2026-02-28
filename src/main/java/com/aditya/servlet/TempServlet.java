package com.aditya.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/convert")
public class TempServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String celsiusRaw = request.getParameter("celsius");

        try {
            double celsius = Double.parseDouble(celsiusRaw);
            double fahrenheit = (celsius * 9 / 5) + 32;

            out.println("<h2>Temperature Conversion</h2>");
            out.println("Celsius: " + celsius + " &deg;C<br>");
            out.println("Fahrenheit: " + fahrenheit + " &deg;F");
        } catch (NumberFormatException ex) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("<h2>Invalid Input</h2>");
            out.println("Please enter a valid number for celsius.");
        }
    }
}
