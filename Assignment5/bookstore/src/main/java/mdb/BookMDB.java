/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mdb;


import Entity.Book;
import service.BookService;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJB;
import jakarta.ejb.MessageDriven;
import jakarta.jms.*;

@MessageDriven(
    activationConfig = {
        @ActivationConfigProperty(
            propertyName = "destinationLookup",
            propertyValue = "jms/bookQueue"
        ),
        @ActivationConfigProperty(
            propertyName = "destinationType",
            propertyValue = "jakarta.jms.Queue"
        )
    }
)
public class BookMDB implements MessageListener {

    @EJB
    private BookService service;

    @Override
    public void onMessage(Message message) {

        System.out.println("📩 Message received in MDB");

        try {
            // Step 1: Convert message
            TextMessage msg = (TextMessage) message;

            // Step 2: Get Book ID
            int bookId = Integer.parseInt(msg.getText());

            System.out.println("Received Book ID: " + bookId);

            // Step 3: Fetch from DB
            Book book = service.findBook(bookId);

            // Step 4: Convert to XML
            String xml =
                    "<book>" +
                    "<id>" + book.getId() + "</id>" +
                    "<name>" + book.getName() + "</name>" +
                    "<author>" + book.getAuthor() + "</author>" +
                    "<price>" + book.getPrice() + "</price>" +
                    "</book>";

            // Step 5: Print XML
            System.out.println("===== GENERATED XML =====");
            System.out.println(xml);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}