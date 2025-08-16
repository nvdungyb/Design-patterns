package creational_patterns.abstract_factory.products.concrete_products;

import creational_patterns.abstract_factory.products.Scrollbar;

public class PMScrollbar implements Scrollbar {
    @Override
    public void scroll() {
        System.out.println("PM Scrollbar is displaying!");
    }
}
