package mvc.model;

import mvc.Observer;
import mvc.Subject;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

public class FruitModel implements Subject {
    private List<Fruit> fruits = new ArrayList<>();
    private Hashtable<String, Order> orders = new Hashtable<>();
    private List<Observer> observers = new ArrayList<>();

    public FruitModel() {
        // Generate initial fruits
        fruits.add(new Fruit("F1", "Chuoi", 2000, 3, "Hanoi"));
        fruits.add(new Fruit("F2", "Buoi", 4000, 6, "Hanoi"));
        fruits.add(new Fruit("F3", "Dua", 5000, 5, "Hanoi"));
    }

    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public Fruit getFruitById(String id) {
        for (Fruit fruit : fruits) {
            if (id.equalsIgnoreCase(fruit.getFruitId())) {
                return fruit;
            }
        }
        return null;
    }

    public boolean addFruit(Fruit fruit) {
        if (getFruitById(fruit.getFruitId()) != null) {
            return false; // Fruit ID already exists
        }
        fruits.add(fruit);
        notifyObservers("Kho hàng đã được thêm một loại trái cây mới: " + fruit.getFruitName());
        return true;
    }

    public List<Fruit> getAvailableFruits() {
        List<Fruit> available = new ArrayList<>();
        for (Fruit fruit : fruits) {
            if (fruit.getQuantity() > 0) {
                available.add(fruit);
            }
        }
        return available;
    }

    public void placeOrder(Order order) {
        if (order == null || order.getPurchasedFruits().isEmpty()) return;

        // Deduct quantities from inventory
        for (Fruit purchasedFruit : order.getPurchasedFruits()) {
            Fruit inventoryFruit = getFruitById(purchasedFruit.getFruitId());
            if (inventoryFruit != null) {
                inventoryFruit.setQuantity(inventoryFruit.getQuantity() - purchasedFruit.getQuantity());
            }
        }

        // Save order
        String uniqueCustomerName = generateUniqueName(order.getCustomerName());
        orders.put(uniqueCustomerName, order);
        
        notifyObservers("Một đơn hàng mới đã được tạo cho khách hàng: " + order.getCustomerName() + ". Số lượng trái cây trong kho đã thay đổi.");
    }

    private String generateUniqueName(String baseName) {
        int count = 0;
        for (String key : orders.keySet()) {
            String originalName = key.split("#")[0];
            if (baseName.equals(originalName)) {
                count++;
            }
        }
        return baseName + "#" + count;
    }

    public Hashtable<String, Order> getOrders() {
        return orders;
    }
}
