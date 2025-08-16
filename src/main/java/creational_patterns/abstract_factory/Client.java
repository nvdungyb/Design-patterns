package creational_patterns.abstract_factory;

import creational_patterns.abstract_factory.factories.WidgetFactory;
import creational_patterns.abstract_factory.products.Scrollbar;
import creational_patterns.abstract_factory.products.Window;

public class Client {
    private Window window;
    private Scrollbar scrollbar;

    public Client(WidgetFactory factory) {
        this.window = factory.createWindow();
        this.scrollbar = factory.createScrollbar();
    }

    public void renderUI() {
        this.window.display();
        this.scrollbar.scroll();
    }
}
