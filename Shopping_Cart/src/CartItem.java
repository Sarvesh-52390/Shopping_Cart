public class CartItem {
    public int cartId;
    public int productId;
    public String email;
    public int quantity;

    public CartItem(int cartId, String email, int productId, int quantity) {
        this.cartId = cartId;
        this.email = email;
        this.productId = productId;
        this.quantity = quantity;
    }
}
