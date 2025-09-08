package com.example.demo1;

import com.example.demo1.entity.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "exercise4Servlet", value = "/exercise4")
public class exercise4 extends HttpServlet {
    private final List<Product> products=new ArrayList<Product>();
    @Override
    public void init() throws ServletException {
        products.add(new Product(1,"Gạo Lứt","Mô tả gạo lứt",20000,"https://login.medlatec.vn//ImagePath/images/20211127/20211127_gao-lut-co-tot-khong-2.png"));
        products.add(new Product(2,"Lạc Rang","Mô tả lạc rang",5000,"https://danviet.ex-cdn.com/files/f1/296231569849192448/2022/8/5/lac-rang-muoi-1659687349531461745645.jpeg"));
        products.add(new Product(3,"Muối Vừng","Mô tả muối vừng",50000,"https://cf.shopee.vn/file/85a100e6c30d8fa0535802b12f179cb1"));
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("products", products);
       request.getRequestDispatcher("exercise4.jsp").forward(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        String image = request.getParameter("image");

        Product newProduct = new Product(id, name, description, price, image);
        products.add(newProduct);

        response.sendRedirect("exercise4"); // quay lại danh sách
    }

}
