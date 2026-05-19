package org.example.element;

import org.example.Main;
import org.example.MouseInfo;

import java.util.ArrayList;
import java.util.List;

public class Screen {

    protected final List<Element> elements = new ArrayList<>();
    protected final List<Element> elementsToDelete = new ArrayList<>();

    protected final List<Window> windows = new ArrayList<>();
    private final List<Window> windowsToDelete = new ArrayList<>();

    protected Parent parent;

    protected final WindowManager manager;

    public Screen() {
        this.parent = null;
        manager = new WindowManager();
    }

    public Screen(Parent parent) {
        this.parent = parent;
        this.manager = null;
    }

    public void addElement(Element element) {
        if (element.parent != null) return;
        this.elements.add(element);
        element.parent = this;
    }

    public void removeElement(Element element) {
        this.elementsToDelete.add(element);
    }

    public void addWindow(Window window) {
        if (window.parent != null) return;
        this.windows.add(window);
        window.parent = this;
    }

    public void removeWindow(Window window) {
        windowsToDelete.add(window);
    }

    public void update() {

        if (manager != null) manager.update(Element.updatePhase.background);

        Window windowTouched = null;
        boolean isWindowTouched = false;

        boolean isMouseClicked = false;

        for (MouseInfo.Button button : Main.mouseInfo.buttons) if (button.isFirstTick) {
            isMouseClicked = true;
            break;
        }

        for (Window window : windows) {
            window.update(Element.updatePhase.background);

            if (isWindowTouched) continue;
            if (!window.isMouseIn()) continue;

            window.update(Element.updatePhase.graphics);

            isWindowTouched = true;

            if (isMouseClicked) windowTouched = window;
        }

        for (Element el : elements) {
            el.update(Element.updatePhase.background);
        }

        if (windowTouched != null) {
            windows.remove(windowTouched);
            windows.add(0, windowTouched);
        }

        if (!windowsToDelete.isEmpty()) {

            for (Window window : windowsToDelete) windows.remove(window);

            windowsToDelete.clear();

        }

        if (elementsToDelete.isEmpty()) return;

        for (Element el : elementsToDelete) elements.remove(el);

        elementsToDelete.clear();

    }

    public void graphicsUpdate() {

        if (manager != null) manager.update(Element.updatePhase.graphics);

        for (Element el : elements) {
            el.update(Element.updatePhase.graphics);
        }
    }

    public void draw() {

        if (manager != null) manager.draw();

        for (Element el : elements) el.draw();
        for (int i = windows.size() - 1; i >= 0; i--) {
            Window el = windows.get(i);
            el.draw();
        }
    }

}
