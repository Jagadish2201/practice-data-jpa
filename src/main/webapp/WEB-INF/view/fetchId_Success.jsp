<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
 isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>your data successfully fetched </h1>
${stu.id }<br>
${stu.name }<br>
${stu.branch }<br>
${stu.age }<br><br><br>

<a href="${pageContext.request.contextPath}/home">
go to the home page
</a>
</body>
</html>