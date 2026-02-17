public class ShopOrderService {
    public void addProduct(String name, double price) {
        System.out.println("Product added: " + name);
    }

    public void createOrder(String userEmail, String productName) {
        System.out.println("Order created for " + userEmail + " with product " + productName);
    }

    public void payOrder(long orderId) {
        System.out.println("Order " + orderId + " has successfully been paid!");
    }
}