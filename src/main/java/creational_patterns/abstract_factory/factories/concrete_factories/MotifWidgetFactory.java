package creational_patterns.abstract_factory.factories.concrete_factories;

import creational_patterns.abstract_factory.factories.WidgetFactory;
import creational_patterns.abstract_factory.products.Scrollbar;
import creational_patterns.abstract_factory.products.Window;
import creational_patterns.abstract_factory.products.concrete_products.MotifScrollbar;
import creational_patterns.abstract_factory.products.concrete_products.MotifWindow;

public class MotifWidgetFactory implements WidgetFactory {
    @Override
    public Window createWindow() {
        return new MotifWindow();
    }

    @Override
    public Scrollbar createScrollbar() {
        return new MotifScrollbar();
    }
}
