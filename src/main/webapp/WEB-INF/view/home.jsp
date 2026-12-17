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
<form action="stu_fetch_by_id" method="get">
<input type="submit" value="fetchData_by_Id">
</form>
<form action="form" method="get">
<input type="submit" value="formFill Up">
</form>
<form action="fetch_all" method="get">
<input type="submit" value="fetch AllData">
</form>

<form action="delete_all" method="get">
<input type="submit" value="delete AllData">
</form>

<form action="delete_byId" method="get">
<input type="submit" value="deleteData_by_Id">
</form>

<form action="update" method="get">
<input type="submit" value="update">
</form>
</body>
</html>