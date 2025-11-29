import java.sql.*;
import java.util.*;

public class OrderDAO {

    public int placeOrder(String email) throws SQLException {
        // create order entry
        String sql = "INSERT INTO ORDERS (CUSTOMER_EMAIL) VALUES (?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, new String[]{"ORDER_ID"})) {

            ps.setString(1, email);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public void addOrderItem(int orderId, int productId, int qty) throws SQLException {
        String sql = "INSERT INTO ORDER_ITEMS (ORDER_ID, PRODUCT_ID, QUANTITY) VALUES (?, ?, ?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.executeUpdate();
        }
    }
}
