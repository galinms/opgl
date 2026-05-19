package org.example.element;

import com.yellog.point.point2.Point2I;

public class ScreenHolder extends Element implements Parent {

    private final Screen screen;

    public ScreenHolder(Point2I localPosition, Point2I size) {
        super(localPosition, size);
        screen = new Screen(this);
    }

    @Override
    public boolean isMouseOnly() {
        if (parent.parent == null) return false;
        return parent.parent.isMouseOnly();
    }

    public Screen getScreen() {
        return screen;
    }

    @Override
    protected void backgroundUpdate() {
        for (Element el : screen.elements) el.update(Element.updatePhase.background);

        if (screen.elementsToDelete.isEmpty()) return;

        for (Element el : screen.elementsToDelete) screen.elements.remove(el);

        screen.elementsToDelete.clear();
    }

    @Override
    protected void graphicsUpdate() {
        for (Element el : screen.elements) el.update(Element.updatePhase.graphics);
    }

    @Override
    protected void doDraw() {
        for (Element element : screen.elements) element.draw();
    }

}
