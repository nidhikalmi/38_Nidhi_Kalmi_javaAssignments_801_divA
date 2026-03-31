/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package mdb;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.TextMessage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@MessageDriven(
    activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Queue"),
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/operationQueue")
    }
)
public class OperationMDB implements MessageListener {

    @Override
    public void onMessage(Message message) {
        try {
            TextMessage tm = (TextMessage) message;
            String msg = tm.getText();

            System.out.println("Received: " + msg);

            // Split message
            String[] parts = msg.split(":");

            String operation = parts[0];
            String table = parts[1];
            String columns = parts.length > 2 ? parts[2] : "";
            String values = parts.length > 3 ? parts[3] : "";
            String where = parts.length > 4 ? parts[4] : "";

            if (operation.equalsIgnoreCase("I")) {
                insert(table, columns, values);
            } else if (operation.equalsIgnoreCase("U")) {
                update(table, columns, values, where);
            } else if (operation.equalsIgnoreCase("D")) {
                delete(table, where);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DB Connection
    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/test", "root", "root"
        );
    }

    // INSERT
    private void insert(String table, String columns, String values) throws Exception {

        String[] cols = columns.split(",");
        String[] vals = values.split(",");

        StringBuilder query = new StringBuilder("INSERT INTO " + table + " (");
        StringBuilder placeholders = new StringBuilder();

        for (int i = 0; i < cols.length; i++) {
            query.append(cols[i]);
            placeholders.append("?");

            if (i < cols.length - 1) {
                query.append(",");
                placeholders.append(",");
            }
        }

        query.append(") VALUES (" + placeholders + ")");

        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(query.toString());

        for (int i = 0; i < vals.length; i++) {
            ps.setString(i + 1, vals[i].replace("'", ""));
        }

        ps.executeUpdate();
        System.out.println("Insert Done!");

        ps.close();
        con.close();
    }

    // UPDATE
    private void update(String table, String column, String value, String where) throws Exception {

        String query = "UPDATE " + table + " SET " + column + "=? " + where;

        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, value.replace("'", ""));

        ps.executeUpdate();
        System.out.println("Update Done!");

        ps.close();
        con.close();
    }

    // DELETE
    private void delete(String table, String where) throws Exception {

        String query = "DELETE FROM " + table + " " + where;

        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(query);

        ps.executeUpdate();
        System.out.println("Delete Done!");

        ps.close();
        con.close();
    }
}