import java.sql.Timestamp;

public class Order {
    public int orderId;
    public String email;
    public Timestamp date;

    public Order(int id, String email, Timestamp date) {
        this.orderId = id;
        this.email = email;
        this.date = date;
    }
}
