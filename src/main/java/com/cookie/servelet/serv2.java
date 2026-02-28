package com.cookie.servelet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/servlet1")

public class serv2 extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        Cookie[] cookies=req.getCookies();
        boolean f=false;
        String name= "";
        if(cookies==null)
        {
            out.println("<h1> you are new user go to homepage</h1>");
        }else {
            for(Cookie c: cookies)
            {
                String tname= c.getName();
                if(tname.equals("username"))
                {
                    f = true;
                    name = c.getValue();
                }
            }
        }

        if (f){
            out.println("DATA RECIVED ON SERV1 ");

//    String name= req.getParameter("name");
            out.println("<h1>Hello ,"+ name +" welcome back</h1>");

            out.println("<h1>thankyou</h1>");
        }else {
            out.println("<h1> you are new user go to homepage</h1>");
        }


    }
}