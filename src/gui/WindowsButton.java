package gui;

public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Windows style Button rendered.");
    }

    @Override
    public void onClick() {
        System.out.println("Windows Button clicked.");
    }
}
