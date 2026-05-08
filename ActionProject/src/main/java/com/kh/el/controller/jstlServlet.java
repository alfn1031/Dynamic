package com.kh.el.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.el.model.dto.Person;

@WebServlet(name = "jstl.do", urlPatterns = { "/jstl.do" })
public class jstlServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public jstlServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// DB갖다온척 -> SELECT
		List<Person> person = new ArrayList();
		person.add(new Person("홍길동",  15, "한양"));
		person.add(new Person("고길동",  40, "마포"));
		person.add(new Person("허균",  22, "스물"));
		// List가 응답으로 옴
		
		request.setAttribute("persons", person);
		
		request.getRequestDispatcher("/WEB-INF/views/custom/JSTL.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
