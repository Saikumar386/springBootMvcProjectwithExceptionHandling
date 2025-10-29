<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
<frm:form action="edit" method="post" modelAttribute="manager" >
<table border="1">
<tr>
<td>Enter id</td>
<td><frm:input path="id"/></td>
</tr>
<tr>
<td>Enter name</td>
<td><frm:input path="name"/></td>
</tr>
<tr>
<td>Enter sal</td>
<td><frm:input path="sal"/></td>
</tr>
<tr>
<td>Enter address</td>
<td><frm:input path="address"/></td>
</tr>
<tr>
<td>Enter phno</td>
<td><frm:input path="phno"/></td>
</tr>
<tr><td><input type="submit" value="submit"></td></tr>
</table>
</frm:form>
</body>
</html>