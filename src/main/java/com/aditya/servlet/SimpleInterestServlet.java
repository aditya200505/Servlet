package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/interest")
public class SimpleInterestServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        double principal = Double.parseDouble(request.getParameter("principal"));
        double rate = Double.parseDouble(request.getParameter("rate"));
        double time = Double.parseDouble(request.getParameter("time"));

        double si = (principal * rate * time) / 100;

        out.println("<html><body>");
        out.println("<h2>Simple Interest Result</h2>");
        out.println("Principal: " + principal + "<br>");
        out.println("Rate: " + rate + "%<br>");
        out.println("Time: " + time + " years<br>");
        out.println("<b>Simple Interest: " + si + "</b>");
        out.println("</body></html>");
    }
}