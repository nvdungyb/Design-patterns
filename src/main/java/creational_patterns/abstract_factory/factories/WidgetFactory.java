package creational_patterns.abstract_factory.factories;

import creational_patterns.abstract_factory.products.Scrollbar;
import creational_patterns.abstract_factory.products.Window;

public interface WidgetFactory {
    Window createWindow();

    Scrollbar createScrollbar();
}
