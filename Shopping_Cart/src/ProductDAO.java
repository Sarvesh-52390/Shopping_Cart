import java.sql.*;
import java.util.*;

public class ProductDAO {

    public void addProduct(String name, double price, int stock) throws SQLException {
        String sql = "INSERT INTO PRODUCT (NAME, PRICE, STOCK) VALUES (?, ?, ?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.executeUpdate();
        }
    }

    public List<Product> getAllProducts() throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT PRODUCT_ID, NAME, PRICE, STOCK FROM PRODUCT";

        try (Connection c = DBConnection.getConnection(); 
             Statement st = c.createStatement(); 
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Product(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getInt(4)));
            }
        }
        return list;
    }

    public Product findProduct(int id) throws SQLException {
        String sql = "SELECT PRODUCT_ID, NAME, PRICE, STOCK FROM PRODUCT WHERE PRODUCT_ID = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Product(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getInt(4));
            }
        }
        return null;
    }

    public void reduceStock(int productId, int q) throws SQLException {
        String sql = "UPDATE PRODUCT SET STOCK = STOCK - ? WHERE PRODUCT_ID = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, q);
            ps.setInt(2, productId);
            ps.executeUpdate();
        }
    }
}
