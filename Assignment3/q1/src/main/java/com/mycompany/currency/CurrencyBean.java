/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package com.mycompany.currency;

import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import jakarta.annotation.Resource;
import javax.sql.DataSource;
import java.sql.*;

/**
 *
 * @author root
 */
@Stateless
@LocalBean
public class CurrencyBean {

    
    
    @Resource(lookup = "jdbc/currency_que1")
    private DataSource ds;

    public double convert(String from, String to, double amount) {
        double rate = 0;

        try (Connection con = ds.getConnection()) {
            String sql = "SELECT rate FROM rates WHERE from_currency=? AND to_currency=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, from);
            ps.setString(2, to);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rate = rs.getDouble("rate");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return amount * rate;
    }
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
