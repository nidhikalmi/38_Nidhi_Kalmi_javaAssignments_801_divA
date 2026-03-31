package servlets;

import jakarta.annotation.Resource;
import jakarta.jms.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class SendMessageServlet extends HttpServlet {

    @Resource(lookup = "jms/operationQueue")
    private Queue queue;

    @Resource(lookup = "jms/operationFactory")
    private ConnectionFactory factory;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Connection con = factory.createConnection();
            Session session = con.createSession(false, Session.AUTO_ACKNOWLEDGE);

            MessageProducer producer = session.createProducer(queue);

            // Example messages
            String msg1 = "I:emp:ename,sal,phone:'prakash',3400,9876543210:";
            String msg2 = "U:emp:sal:5000:where empid=1";
            String msg3 = "D:emp:::where empid=2";

            TextMessage message = session.createTextMessage(msg1);

            producer.send(message);

            System.out.println("Message Sent!");

            session.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}