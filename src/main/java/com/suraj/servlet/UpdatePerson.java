package com.suraj.servlet;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.suraj.entity.Person;

@WebServlet("/UpdatePerson")
public class UpdatePerson extends HttpServlet{
	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
		int id = Integer.parseInt(req.getParameter("id"));
		String email = req.getParameter("email");
		String phono = req.getParameter("phono");
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("person-unit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person person = em.find(Person.class, id);
		
		if(person != null) {
			et.begin();
			person.setEmail(email);;
			person.setPhono(phono);
			
			et.commit();
			
			resp.getWriter().println("Updated successfully");
		}else {
			resp.getWriter().println("Person Not Found");
		}
		
		em.close();
		emf.close();
		
	}

}
