package servlet.controller;

import java.io.IOException;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servlet.dto.Employee;

@WebServlet("/ser")
public class Service extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1. Get data from form
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");

        // 2. Create object
        Employee e = new Employee();
        e.setId(id);
        e.setName(name);

        // 3. Hibernate setup
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();

        // 4. Store in DB
        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();

        resp.getWriter().println("Data Stored Successfully!");
    }
}