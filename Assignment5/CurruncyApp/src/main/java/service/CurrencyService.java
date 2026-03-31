/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
*/
package service;

import entity.Currency;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Stateless
public class CurrencyService {

    @PersistenceContext(unitName = "currencyPU")
    private EntityManager em;

    public double convert(String from, String to, double amount) {

        TypedQuery<Currency> query = em.createQuery(
            "SELECT c FROM Currency c WHERE c.fromCurrency = :f AND c.toCurrency = :t",
            Currency.class
        );

        query.setParameter("f", from);
        query.setParameter("t", to);

        Currency c = query.getSingleResult();

        return amount * c.getRate();
    }
}
