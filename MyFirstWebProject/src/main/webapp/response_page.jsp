<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	String name = (String)request.getAttraibute("name");
	String gender = (String)request.getAttraibute("gender");
	int age = (int)request.getAttraibute("age");
	String[] foods = (String[])request.getAttribute("foods");
	double height = (double)request.getAttraibute("height");
	String city = (String)request.getAttraibute("city");
	
%>    
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>응답 페이지</title>
</head>
<body>
	<h1>진짜 애가 위임받음?</h1>
	
	지역 <%= city %> <br>
	
	성별 : 
	<% if("선택 안 함".equals(gender)) { %>
		선택 안 했음 <br>
	<% } else if ("남자".equals(gender)) { %>
		남자 <br>
	<% } else { %>
		여자 <br>
	<% } %>
	
	좋아하는 음식 : 
	<% if(foods == null) { %>
		안골랐음
	<% } else { %>
		<ul>
			<% for(int i = 0; i < foods.length; i++) {  %>
				<li><%foods[i] %> </li>
			<% } %>
		</ul>
		입니다.
	<% } %>
	
	<hr>
	
	${ msg }
			
 
</body>
</html>