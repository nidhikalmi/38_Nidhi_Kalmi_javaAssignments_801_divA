/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejb;

import jakarta.ejb.Stateless;
import jakarta.annotation.Resource;
import javax.sql.DataSource;
import java.sql.*;

@Stateless
public class ShopBean {

    @Resource(lookup = "jdbc/shopdb_que3")
    DataSource ds;

    // ===== CATEGORY CRUD =====
    public void addCategory(int id, String name) throws Exception {
        Connection con = ds.getConnection();
        PreparedStatement ps =
          con.prepareStatement("INSERT INTO category_master VALUES (?,?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.executeUpdate();
        con.close();
    }

    public ResultSet getCategories() throws Exception {
        Connection con = ds.getConnection();
        Statement st = con.createStatement();
        return st.executeQuery("SELECT * FROM category_master");
    }

    public void deleteCategory(int id) throws Exception {
        Connection con = ds.getConnection();
        PreparedStatement ps =
          con.prepareStatement("DELETE FROM category_master WHERE category_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    // ===== PRODUCT CRUD =====
    public void addProduct(int id, String name, double price, int stock, int cid) throws Exception {
        Connection con = ds.getConnection();
        PreparedStatement ps =
          con.prepareStatement("INSERT INTO product_master VALUES (?,?,?,?,?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setDouble(3, price);
        ps.setInt(4, stock);
        ps.setInt(5, cid);
        ps.executeUpdate();
        con.close();
    }

    public ResultSet getProducts() throws Exception {
        Connection con = ds.getConnection();
        Statement st = con.createStatement();
        return st.executeQuery("SELECT * FROM product_master");
    }

    public void deleteProduct(int id) throws Exception {
        Connection con = ds.getConnection();
        PreparedStatement ps =
          con.prepareStatement("DELETE FROM product_master WHERE product_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
