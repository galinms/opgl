package org.example.element;

import com.yellog.point.point2.Point2I;
import org.example.Main;

public class Boarder extends Element {

    public static final int boarderHeight = 20;

    public Boarder(int width) {
        super(new Point2I(0, -boarderHeight), new Point2I(width, boarderHeight));
    }

    protected Point2I mousePosition = new Point2I(0, 0);
    protected boolean isShift = false;

    @Override
    public boolean isMouseIn() {
        return getGlobalPosition().moreA(Main.mouseInfo.position) && new Point2I(getGlobalPosition()).add(getSize()).subX(10).lessA(Main.mouseInfo.position);
    }

    @Override
    public void graphicsUpdate() {
        if (!isMouseIn()) return;
        if (!Main.mouseInfo.buttons.get(0).isFirstTick) return;
        mousePosition.set(parent.parent.getMousePosition());
        isShift = true;
    }

    @Override
    protected void backgroundUpdate() {
        if (!isShift) return;
        if (Main.mouseInfo.buttons.get(0).isPress) return;
        isShift = false;
    }

    @Override
    protected final void doDraw() {
    }
}
