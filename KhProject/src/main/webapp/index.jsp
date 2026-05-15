<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>KH 501</title>
</head>
<body>
	<!-- 
		WEB환경에서의 CRUD
		
		* 회원서비스
		로그인/로그아웃, 회원가입, 내정보 조회, 내정보 변경, 비밀번호변경, 회원 탈퇴
		
		* 일반게시판서비스
		게시글 목록조회, 전체조회, 게시글작성, 게시글수정, 게시글삭제, 댓글서비스, 게시글검색
		
		*사진게시판서비스	
		사진게시글목록조회, 상세조회, 게시글작성
	 -->
	 
	 <jsp:include page="WEB-INF/views/include/header.jsp" />
	 <jsp:include page="WEB-INF/views/include/main.jsp" />
	 <jsp:include page="WEB-INF/views/include/footer.jsp" />
	 
	 
	 <!-- 예고편 -->
	 <a href="insert.notice">노티스 인서드</a>
	 <hr>
	 <a href="select,notice"> </a>
	 
	 
</body>
</html>