package com.example.exercise1;

import java.io.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "Exercise4", value = "/Exercise4")
public class Exercise4 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("Exercise4.jsp").forward(request, response);

    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        // Lấy dữ liệu từ form
        String usdString = request.getParameter("usd");
        String rateString = request.getParameter("rate");

        double usd = Double.parseDouble(usdString);
        double rate = Double.parseDouble(rateString);
        double vnd = usd * rate; // Tính toán VND

        // Đưa dữ liệu vào request để chuyển tiếp đến JSP
        request.setAttribute("usd", usd);
        request.setAttribute("rate", rate);
        request.setAttribute("vnd", vnd);

        // Chuyển tiếp đến JSP để hiển thị kết quả
        request.getRequestDispatcher("result.jsp").forward(request, response);
    }
}
