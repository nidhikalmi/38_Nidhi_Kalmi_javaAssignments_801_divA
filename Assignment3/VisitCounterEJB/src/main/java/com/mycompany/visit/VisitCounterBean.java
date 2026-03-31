/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.visit;

import jakarta.ejb.Stateful;
import jakarta.annotation.Resource;
import javax.sql.DataSource;
import java.sql.*;

@Stateful
public class VisitCounterBean {

    @Resource(lookup = "jdbc/visitdb")
    private DataSource ds;

    public int countVisit(String ip) {
        int count = 1;

        try (Connection con = ds.getConnection()) {

            PreparedStatement ps =
              con.prepareStatement("SELECT visit_count FROM visit_log WHERE ip_address=?");
            ps.setString(1, ip);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1) + 1;

                PreparedStatement ups =
                  con.prepareStatement("UPDATE visit_log SET visit_count=? WHERE ip_address=?");
                ups.setInt(1, count);
                ups.setString(2, ip);
                ups.executeUpdate();
            } else {
                PreparedStatement ins =
                  con.prepareStatement("INSERT INTO visit_log VALUES(?,?)");
                ins.setString(1, ip);
                ins.setInt(2, count);
                ins.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}