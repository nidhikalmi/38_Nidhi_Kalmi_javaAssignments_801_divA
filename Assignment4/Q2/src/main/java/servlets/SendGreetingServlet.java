/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import jakarta.annotation.Resource;
import jakarta.jms.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class SendGreetingServlet extends HttpServlet {

    @Resource(lookup = "jms/greetingTopic")
    private Topic topic;

    @Resource(lookup = "jms/topicFactory")
    private ConnectionFactory factory;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Connection con = factory.createConnection();
            Session session = con.createSession(false, Session.AUTO_ACKNOWLEDGE);

            MessageProducer producer = session.createProducer(topic);

            String msg = "Hello from Servlet to Topic!";

            TextMessage message = session.createTextMessage(msg);

            producer.send(message);

            System.out.println("Message Sent to Topic!");

            session.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}