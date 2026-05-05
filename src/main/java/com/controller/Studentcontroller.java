package com.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.model.Student;

@Controller
public class Studentcontroller {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("Dev");

    @RequestMapping("/reg")
    public String insert() {
        return "Register.jsp";
    }

    @RequestMapping("/save")
    public String save(Student s) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();

        em.persist(s);

        et.commit();

        return "display.jsp";
    }
    @RequestMapping("/fetchbyid")
    public String fetchById(@RequestParam("id") int id,
                            HttpServletRequest req) {

        EntityManager em = emf.createEntityManager();

        Student s = em.find(Student.class, id);

        req.setAttribute("data", s);

        return "fetchbyid.jsp";
    }
    @RequestMapping("/delete")
    public String delete(@RequestParam("id") int id,
                         HttpServletRequest req) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Student s = em.find(Student.class, id);

        et.begin();

        em.remove(s);

        et.commit();

        req.setAttribute("msg", "Student Deleted Successfully");

        return "delete.jsp";
    }
}