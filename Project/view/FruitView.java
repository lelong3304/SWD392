package mvc.view;

import mvc.Observer;
import mvc.model.Fruit;
import mvc.model.Order;

import java.util.Hashtable;
import java.util.List;

public class FruitView implements Observer {

    @Override
    public void update(String message) {
        System.out.println("\n[THÔNG BÁO TỪ MODEL] " + message);
    }

    public void displayMenu() {
        System.out.println("====== FRUIT SHOP SYSTEM ======");
        System.out.println("1. Create Fruit");
        System.out.println("2. View orders");
        System.out.println("3. Shopping (for buyer)");
        System.out.println("4. Exit");
    }

    public void displayAvailableFruits(List<Fruit> fruits) {
        if (fruits.isEmpty()) {
            System.out.println("Out of stock.");
            return;
        }
        System.out.println("List of available fruits:");
        System.out.printf("%-10s%-20s%-20s%-15s\n", "Item", "Fruit name", "Origin", "Price");
        int countItem = 1;
        for (Fruit fruit : fruits) {
            System.out.printf("%-10d%-20s%-20s%-15.0f$\n", countItem++,
                    fruit.getFruitName(), fruit.getOrigin(),
                    fruit.getPrice());
        }
    }

    public void displayOrder(Order order) {
        double total = 0;
        System.out.printf("%15s%15s%15s%15s\n", "Product", "Quantity", "Price", "Amount");
        for (Fruit fruit : order.getPurchasedFruits()) {
            double amount = fruit.getPrice() * fruit.getQuantity();
            System.out.printf("%15s%15d%15.0f$%15.0f$\n", fruit.getFruitName(),
                    fruit.getQuantity(), fruit.getPrice(), amount);
            total += amount;
        }
        System.out.println("Total: " + total + "$");
    }

    public void displayAllOrders(Hashtable<String, Order> orders) {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (String key : orders.keySet()) {
            String customerName = key.split("#")[0];
            System.out.println("Customer: " + customerName);
            displayOrder(orders.get(key));
            System.out.println();
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
