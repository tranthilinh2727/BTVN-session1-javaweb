<%@ page import="java.util.List" %>
<%@ page import="com.example.exercise1.Customer" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Customer table</title>
    <style>
        body{
            font-family: Arial;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h1{text-align: center;
        color: #333}
        table{       width: 80%;
            margin: 20px auto;
            border: 1px solid #ddd;
            border-collapse: collapse;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        th, td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
        tr:hover {
            background-color: #f1f1f1;
        }
        img {
            border-radius: 50%;
            border: 2px solid #ddd}
    </style>
</head>
<body>
<h1>Customer List</h1>
<table>
<tr>
    <th>STT</th>
    <th>Name</th>
    <th>Date of birth </th>
    <th>Address</th>
    <th>Image</th>
</tr>
<%List< Customer>customers=(List<Customer>) request.getAttribute("customers");
if(customers!=null){
    int index=1;
    for (Customer customer:customers){%>
<tr>
    <td><%=index++%></td>
    <td><%=customer.getName()%></td>
    <td><%=customer.getDateofBirth()%></td>
    <td><%=customer.getAddress()%></td>
    <td><img width="100" height="100" src="<%=customer.getImage()%>"></td>
</tr>
<%}}
    else{
%>
<tr>
    <td colspan="5" style="text-align: center;">No customers found.</td>
</tr>
<%
    }
%>
</table>
</body>
</html>
