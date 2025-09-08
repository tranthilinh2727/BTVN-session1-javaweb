package com.example.exercise1;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "Exercise1Servlet", value = "/Exercise1")
public class Exercise1 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        request.setAttribute("time", LocalDateTime.now().format(formatter));
        request.getRequestDispatcher("Exercise1.jsp").forward(request, response);
    }
}
