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

@WebServlet("/PersonServlet")
public class PersonServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
	throws ServletException, IOException{
		
		//reading data from HTML form
		
		String name  = req.getParameter("name");
		String email = req.getParameter("email");
		String phono = req.getParameter("phono");
		
		//creating person object
		Person person = new Person();
		
		//setting values
		person.setName(name);
		person.setEmail(email);
		person.setPhono(phono);
		
		//hibernate/JPA connection
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("person-unit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		
		et.begin();
		em.persist(person);
		et.commit();
		
		em.close();
		emf.close();
		resp.getWriter().println("Data saved");
	}

}
