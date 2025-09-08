package com.example.demo1;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "exercise1Servlet", value = "/exercise1")
public class exercise1 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       request.setCharacterEncoding("UTF-8");
       request.getRequestDispatcher("/exercise1.jsp").forward(request, response);
    }
}
