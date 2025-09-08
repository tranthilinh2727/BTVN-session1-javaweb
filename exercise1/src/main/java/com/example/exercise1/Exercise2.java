package com.example.exercise1;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "Exercise2", value = "/Exercise2")
public class Exercise2 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
request.setAttribute("ID",1);
request.setAttribute("name" , "Huấn");
request.setAttribute("Email","huanrose@gmail.com");
request.setAttribute("age",18);
        request.getRequestDispatcher("Exercise2.jsp").forward(request, response);
    }
}
