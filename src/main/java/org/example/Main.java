package org.example;

import org.example.controller.ShapeController;
import org.example.model.Circle;
import org.example.model.ShapeModel;
import org.example.view.ShapeView;

public class Main {
    public static void main(String[] args) {
        ShapeModel model = new ShapeModel();
        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(model, view);

        // Отримання всіх фігур з масиву
        controller.getShapes();

        // Сумарна площа всіх фігур
        controller.showTotalArea();

        // Сумарна площа кіл
        System.out.println("Total Circle area: " +
                model.calculateTotalAreaByType(Circle.class));

        // Сортування за площею
        model.sortByArea();
        System.out.println("\nShapes sorted by area:");
        controller.getShapes();

        // Сортування за кольором
        model.sortByColor();
        System.out.println("\nShapes sorted by color:");
        controller.getShapes();
    }
}