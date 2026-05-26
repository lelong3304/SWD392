package mvc.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String customerName;
    private List<Fruit> purchasedFruits;

    public Order(String customerName) {
        this.customerName = customerName;
        this.purchasedFruits = new ArrayList<>();
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<Fruit> getPurchasedFruits() {
        return purchasedFruits;
    }

    public void addFruit(Fruit fruit) {
        // Check if fruit already in order to merge quantity
        for (Fruit f : purchasedFruits) {
            if (f.getFruitId().equalsIgnoreCase(fruit.getFruitId())) {
                f.setQuantity(f.getQuantity() + fruit.getQuantity());
                return;
            }
        }
        // If not found, add new
        purchasedFruits.add(new Fruit(fruit.getFruitId(), fruit.getFruitName(), fruit.getPrice(), fruit.getQuantity(), fruit.getOrigin()));
    }
}
