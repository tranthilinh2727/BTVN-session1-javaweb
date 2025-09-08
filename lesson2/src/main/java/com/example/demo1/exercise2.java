package com.example.demo1;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "exercise2Servlet", value = "/exercise2")
public class exercise2 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("age",10);
      request.getRequestDispatcher("exercise2.jsp").forward(request,response);
    }
}
