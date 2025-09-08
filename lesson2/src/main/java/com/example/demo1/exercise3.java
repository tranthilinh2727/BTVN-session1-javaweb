package com.example.demo1;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "exercise3Servlet", value = "/exercise3")
public class exercise3 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("exercise3.jsp").forward(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    double firstNumber=Double.parseDouble(request.getParameter("first-number"));
    double secondNumber=Double.parseDouble(request.getParameter("second-number"));
    String operator=request.getParameter("operator");
    double result=0;
    String message="";
    switch(operator) {
        case "+":
            result=firstNumber+secondNumber;
            break;
        case  "-":
            result=firstNumber-secondNumber;
            break;
        case  "*":
            result=firstNumber*secondNumber;
            break;
        case  "/":
            if (secondNumber == 0) {message="Không thể chia cho 0";}
            else {result = firstNumber/secondNumber;}
            break;


    }
 request.setAttribute("result",message.isEmpty()?result:message);
    request.getRequestDispatcher("result.jsp").forward(request, response);}
}
