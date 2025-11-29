import java.sql.*;
import java.util.*;

public class CartDAO {

    public void addToCart(String email, int productId, int qty) throws SQLException {
        String sql = "INSERT INTO CART (CUSTOMER_EMAIL, PRODUCT_ID, QUANTITY) VALUES (?, ?, ?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.executeUpdate();
        }
    }

    public List<CartItem> getCart(String email) throws SQLException {
        List<CartItem> list = new ArrayList<>();
        String sql = "SELECT CART_ID, CUSTOMER_EMAIL, PRODUCT_ID, QUANTITY FROM CART WHERE CUSTOMER_EMAIL = ?";

        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new CartItem(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getInt(4)
                    ));
                }
            }
        }
        return list;
    }

    public void clearCart(String email) throws SQLException {
        String sql = "DELETE FROM CART WHERE CUSTOMER_EMAIL = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.executeUpdate();
        }
    }
}
