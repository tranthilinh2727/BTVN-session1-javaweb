package com.example.exercise1;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "Exercise3", value = "/Exercise3")
public class Exercise3 extends HttpServlet {
    private int Customer;
    private final List<Customer>customers=new ArrayList<Customer>();
    public void init()throws ServletException {
        //fill dữ liệu
        customers.add(new Customer(1,"Nguyễn Văn A", LocalDate.of(1983,8,20),"Hà Nội","https://jbagy.me/wp-content/uploads/2025/03/Hinh-anh-avatar-cute-chibi-nu-ngo-nghinh-9.jpg"));
        customers.add(new Customer(2,"Nguyễn Văn B", LocalDate.of(1993,8,20),"Nghệ An","https://jbagy.me/wp-content/uploads/2025/03/Hinh-anh-avatar-cute-chibi-nu-ngo-nghinh-9.jpg"));
        customers.add(new Customer(3,"Nguyễn Văn C", LocalDate.of(1985,8,20),"Hà Tĩnh","https://jbagy.me/wp-content/uploads/2025/03/Hinh-anh-avatar-cute-chibi-nu-ngo-nghinh-9.jpg"));
        customers.add(new Customer(4,"Nguyễn Văn D", LocalDate.of(1989,8,20),"Hà Nội","https://jbagy.me/wp-content/uploads/2025/03/Hinh-anh-avatar-cute-chibi-nu-ngo-nghinh-9.jpg"));
        customers.add(new Customer(5,"Nguyễn Văn E", LocalDate.of(1990,8,20),"Hà Nội","https://jbagy.me/wp-content/uploads/2025/03/Hinh-anh-avatar-cute-chibi-nu-ngo-nghinh-9.jpg"));

    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("customers", customers);
        request.getRequestDispatcher("Exercise3.jsp").forward(request, response);
    }
}
