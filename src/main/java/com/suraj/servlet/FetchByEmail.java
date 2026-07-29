package com.suraj.servlet;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.suraj.entity.Person;

@WebServlet("/FetchByEmail")
public class FetchByEmail extends HttpServlet{
	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException{
		
		String email = req.getParameter("email");
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("person-unit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query q = em.createQuery("select p from Person p where p.email=:email");
		
		q.setParameter("email", email);
		
		try {
			Person person = (Person) q.getSingleResult();
			resp.getWriter().println("Name: "+person.getName()+"<br>"+"Email: "+person.getEmail()+"<br>"+"Phone: "+person.getPhono());
		} catch (Exception e) {
			resp.getWriter().println("No data found");
		}
		em.close();
		emf.close();
		
	}
}
