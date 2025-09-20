package gui;

public class ApplicationUI {
    private final Button button;
    private final Checkbox checkbox;

    public ApplicationUI(GUIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void render() {
        button.render();
        checkbox.render();
    }

    public void simulateUserActions() {
        button.onClick();
        checkbox.toggle();
    }
}
