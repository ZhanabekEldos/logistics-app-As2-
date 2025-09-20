package gui;

public class WindowsCheckbox implements Checkbox {
    private boolean checked = false;

    @Override
    public void render() {
        System.out.println("Windows style Checkbox rendered. Checked: " + checked);
    }

    @Override
    public void toggle() {
        checked = !checked;
        System.out.println("Windows Checkbox toggled. Now: " + checked);
    }
}
