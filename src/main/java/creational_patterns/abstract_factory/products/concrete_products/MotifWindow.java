package creational_patterns.abstract_factory.products.concrete_products;

import creational_patterns.abstract_factory.products.Window;

public class MotifWindow implements Window {
    @Override
    public void display() {
        System.out.println("Motif Window is displaying!");
    }
}
