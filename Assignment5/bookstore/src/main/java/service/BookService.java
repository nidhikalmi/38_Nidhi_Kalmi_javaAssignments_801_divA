/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package service;

import Entity.Book;
import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author jeel
 */
@Stateless
@LocalBean
public class BookService {

     @PersistenceContext(unitName = "bookPU")
    private EntityManager em;

    public Book findBook(int id) {
        return em.find(Book.class, id);
    }
}
