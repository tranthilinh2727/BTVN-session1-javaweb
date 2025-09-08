<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Kiểm tra độ tuổi</title>
    <style>
        .css{text-align:center}
    </style>
</head>
<body>
<h1 style="text-align: center ; margin-top: 50px">Tuổi của bạn là : ${age}</h1>
<c:if test="${not empty age and age < 12}">
    <h1  class="css">Bạn là trẻ em</h1>
</c:if>

<c:if test="${not empty age and age >= 12 and age < 18}">
    <h1  class="css">Bạn là thiếu niên</h1>
</c:if>

<c:if test="${not empty age and age >= 18}">
    <h1 class="css">Bạn là người trưởng thành</h1>
</c:if>
</body>
</html>
