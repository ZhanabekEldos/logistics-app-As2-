package gui;

public class MainUI {
    public static void main(String[] args) {
        // Здесь можно выбирать фабрику (Windows, Mac, Linux и т.д.)
        GUIFactory factory = new WindowsFactory();

        ApplicationUI app = new ApplicationUI(factory);

        System.out.println("=== Rendering UI ===");
        app.render();

        System.out.println("=== Simulating user actions ===");
        app.simulateUserActions();
    }
}
