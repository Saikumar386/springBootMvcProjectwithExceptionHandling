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
<%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix = "c" %>
<c:choose>
<c:when test="${!empty resultmang }">
<table border="1"  align="center"  bgcolor="darkkhaki">
<tr color="darkgreen">
<th>id</th><th>name</th><th>address</th><th>sal</th><th>phno</th>
</tr>
<c:forEach var="flip"  items="${resultmang}">
<tr>
<td>${flip.id}</td>
<td>${flip.name}</td>
<td>${flip.address}</td>
<td>${flip.sal}</td>
<td>${flip.phno}</td>
<td><a href="edit?no=${flip.id }">delete</a>&nbsp;&nbsp;
       <a href="delete?no=${flip.id }"><img src="images/delete.png"   width="40px"></a>&nbsp;&nbsp;
</td>
</tr>
</c:forEach>
</table>
</c:when>
</c:choose>

</body>
</html>