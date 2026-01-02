<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"  %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>list of hobbies</title>

</head>
<body>
<%@ include file="header.jsp" %>

<h1> Welcome to hobby home! </h1>
<h2>Welcome <sec:authentication property="principal.username"/></h2>
<h2>Permission <sec:authentication property="principal.authorities"/></h2>
<h3> List of hobbies</h3>
<table border="1">
<thead>
<tr>
<th>ID</th>
<th>HOBBYNAME</th>
<th>PERSONNAME</th>
<th>TYPE</th>
</tr>
</thead>
<tbody>
<c:forEach var="hobby" items="${hobbies}">
<tr>
<td><c:out value="${hobby.id}"></c:out></td>
<td><c:out value="${hobby.name}"></c:out></td>
<td><c:out value="${hobby.added_by}"></c:out></td>
<td><c:out value="${hobby.type}"></c:out></td>
<sec:authorize access="hasRole('ADMIN')">
<td><a href="updateHobbyForm?id=<c:out value="${hobby.id}"></c:out>">update</a></td>
<td><a href="deleteHobby?id=<c:out value="${hobby.id}"></c:out>">delete</a></td>
</sec:authorize>
</tr>
</c:forEach>
</tbody>
</table>
</body>
</html>

