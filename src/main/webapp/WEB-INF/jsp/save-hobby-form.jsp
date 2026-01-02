<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>save hobby</title>
</head>
<body>
<%@ include file="header.jsp" %>
<c:if test="${hobby==null}">
<h1> Add new Hobby</h1>
<form action="addHobby" method="post">
</c:if>
<c:if test="${hobby!=null}">
<h1> Update a hobby</h1>
<form action="updateHobby" method="post">
</c:if>
<input type="hidden" name="id" value='<c:out value="${hobby.id}"></c:out>'/>
hobbyname:  <input type="text" name="name" size="32" value='<c:out value="${hobby.name}"></c:out>' required/>
addedBy:  <input type="text" name="added_by" size="32" value='<c:out value="${hobby.added_by}"></c:out>' required/>
type:  <input type="text" name="type" size="32" value='<c:out value="${hobby.type}"></c:out>'>
<c:if test="${hobby==null}"> 
<input type="submit" value="Add" />
</c:if>
<c:if test="${hobby!=null}">
<input type="submit" value="Update" />
</c:if>

</form>
<h3>
<%= request.getAttribute("message")==null?"":request.getAttribute("message") %>
</h3>

</body>
</html>