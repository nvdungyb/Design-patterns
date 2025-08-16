package creational_patterns.abstract_factory.factories.concrete_factories;

import creational_patterns.abstract_factory.factories.WidgetFactory;
import creational_patterns.abstract_factory.products.Scrollbar;
import creational_patterns.abstract_factory.products.Window;
import creational_patterns.abstract_factory.products.concrete_products.PMScrollbar;
import creational_patterns.abstract_factory.products.concrete_products.PMWindow;

public class PMWidgetFactory implements WidgetFactory {
    @Override
    public Window createWindow() {
        return new PMWindow();
    }

    @Override
    public Scrollbar createScrollbar() {
        return new PMScrollbar();
    }
}
