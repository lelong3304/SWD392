package mvc;

import mvc.controller.FruitController;
import mvc.model.FruitModel;
import mvc.view.FruitView;

public class Main {
    public static void main(String[] args) {
        // 1. Create Model
        FruitModel model = new FruitModel();
        
        // 2. Create View
        FruitView view = new FruitView();
        
        // 3. Register View as Observer of Model
        model.attach(view);
        
        // 4. Create Controller, linking Model and View
        FruitController controller = new FruitController(model, view);
        
        // 5. Start Application
        controller.start();
    }
}
