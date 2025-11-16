import controller.OrderController;
import model.*;
import view.OrderView;

public class App {
    public static void main(String[] args) {

        // Step 1: Create customer and products
        Customer customer = new Customer(1, "Alice Johnson", "alice@example.com");
        Product p1 = new Product(101, "Red Dress", 59.99);
        Product p2 = new Product(102, "Blue Handbag", 89.50);

        // Step 2: Create Order
        Order order = new Order(5001, customer);
        OrderController controller = new OrderController(order);

        // Step 3: Add Products
        controller.addProductToOrder(p1);
        controller.addProductToOrder(p2);

        // Step 4: Choose Payment Method
        PaymentStrategy paymentStrategy = new CreditCardPayment("1234-5678-9012", "Alice Johnson");

        // Step 5: Process Payment
        controller.processOrderPayment(paymentStrategy);

        // Step 6: Display Order Details
        OrderView view = new OrderView();
        view.displayOrderDetails(controller.getOrder());
    }
}
