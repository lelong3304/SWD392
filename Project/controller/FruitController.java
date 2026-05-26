package mvc.controller;

import mvc.model.Fruit;
import mvc.model.FruitModel;
import mvc.model.Order;
import mvc.utils.Validation;
import mvc.view.FruitView;

import java.util.List;

public class FruitController {
    private FruitModel model;
    private FruitView view;
    private Validation validation;

    public FruitController(FruitModel model, FruitView view) {
        this.model = model;
        this.view = view;
        this.validation = new Validation();
    }

    public void start() {
        while (true) {
            view.displayMenu();
            int choice = validation.inputInt("Enter choice: ", 1, 4);
            switch (choice) {
                case 1:
                    createFruit();
                    break;
                case 2:
                    view.displayAllOrders(model.getOrders());
                    break;
                case 3:
                    shopping();
                    break;
                case 4:
                    view.showMessage("Exiting system.");
                    return;
            }
        }
    }

    private void createFruit() {
        while (true) {
            String fruitId = validation.inputString("Enter id: ", ".+");

            if (model.getFruitById(fruitId) != null) {
                view.showMessage("ID already exists!");
                continue;
            }

            String fruitName = validation.inputString("Enter name: ", "[A-Za-z\\s]+");
            double price = validation.inputDouble("Enter price: ", 1, Double.MAX_VALUE);
            int quantity = validation.inputInt("Enter quantity: ", 1, Integer.MAX_VALUE);
            String origin = validation.inputString("Enter origin: ", "[A-Za-z\\s]+");

            Fruit newFruit = new Fruit(fruitId, fruitName, price, quantity, origin);
            model.addFruit(newFruit);

            if (!validation.checkInputYN("Do you want to continue?")) {
                break;
            }
        }
    }

    private void shopping() {
        List<Fruit> availableFruits = model.getAvailableFruits();
        if (availableFruits.isEmpty()) {
            view.showMessage("Out of stock.");
            return;
        }

        Order currentOrder = new Order(""); // Temporary order without name

        while (true) {
            availableFruits = model.getAvailableFruits();
            if (availableFruits.isEmpty()) {
                view.showMessage("Out of stock.");
                break;
            }

            view.displayAvailableFruits(availableFruits);
            int itemChoice = validation.inputInt("Enter item: ", 1, availableFruits.size());

            Fruit selectedFruit = availableFruits.get(itemChoice - 1);
            view.showMessage("You selected: " + selectedFruit.getFruitName());

            int quantity = validation.inputInt("Enter quantity: ", 0, selectedFruit.getQuantity());

            if (quantity > 0) {
                Fruit orderedFruit = new Fruit(selectedFruit.getFruitId(), selectedFruit.getFruitName(), 
                                               selectedFruit.getPrice(), quantity, selectedFruit.getOrigin());
                currentOrder.addFruit(orderedFruit);
                // Temporarily reduce local quantity to reflect in next loop iteration
                selectedFruit.setQuantity(selectedFruit.getQuantity() - quantity); 
            }

            if (!validation.checkInputYN("Do you want to continue?")) {
                break;
            }
        }

        if (currentOrder.getPurchasedFruits().isEmpty()) {
            view.showMessage("No items in order.");
        } else {
            view.displayOrder(currentOrder);
            String name = validation.inputString("Enter your name to complete order: ", "[A-Za-z\\s]+");
            
            // Re-create order with correct name
            Order finalOrder = new Order(name);
            for(Fruit f : currentOrder.getPurchasedFruits()){
                finalOrder.addFruit(f);
            }

            model.placeOrder(finalOrder); // This will update real inventory and trigger observer
            view.showMessage("Order placed successfully!");
        }
    }
}
