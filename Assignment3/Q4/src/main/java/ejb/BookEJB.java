package ejb;

import jakarta.ejb.Stateless;
import jakarta.annotation.Resource;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import model.CartItem;

@Stateless
public class BookEJB {

    @Resource(lookup = "jdbc/bookshop_que4")
    DataSource ds;

    // Get All Books
    public ResultSet getBooks() throws Exception {
        Connection con = ds.getConnection();
        Statement st = con.createStatement();
        return st.executeQuery("SELECT * FROM Book_Master");
    }

    // Get Single Book
    public CartItem getBookById(int id) throws Exception {

        Connection con = ds.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM Book_Master WHERE book_id=?");

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new CartItem(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getDouble("price"),
                    1
            );
        }
        return null;
    }

    // Create Order
    public int createOrder() throws Exception {

        Connection con = ds.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Orders() VALUES()",
                Statement.RETURN_GENERATED_KEYS);

        ps.executeUpdate();
        ResultSet rs = ps.getGeneratedKeys();
        rs.next();
        return rs.getInt(1);
    }

    // Insert Order Item
    public void addOrderItem(int orderId, CartItem item) throws Exception {

        Connection con = ds.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Order_Items(order_id,book_id,quantity,price) VALUES(?,?,?,?)");

        ps.setInt(1, orderId);
        ps.setInt(2, item.getBookId());
        ps.setInt(3, item.getQuantity());
        ps.setDouble(4, item.getPrice());

        ps.executeUpdate();
    }
}
