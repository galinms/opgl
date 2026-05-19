package org.example.element;

import com.yellog.point.point2.Point2I;
import org.example.Main;
import org.lwjgl.opengl.GL11;

public abstract class Element {

    public Element(Point2I localPosition, Point2I size) {
        this.localPosition = new Point2I(localPosition);
        this.size = new Point2I(size);
    }

    protected Screen parent = null;

    private final Point2I localPosition;
    private final Point2I size;

    public Point2I getLocalPosition() {
        return localPosition;
    }

    public Point2I getGlobalPosition() {
        if (parent == null || parent.parent == null) return getLocalPosition();
        if (parent.parent instanceof Window) return new Point2I(parent.parent.getGlobalPosition()).add(getLocalPosition()).addY(Boarder.boarderHeight);
        return new Point2I(parent.parent.getGlobalPosition()).add(getLocalPosition());
    }

    public void setLocalPosition(Point2I localPosition) {
        this.localPosition.set(localPosition);
    }

    public Point2I getSize() {
        return size;
    }

    public void setSize(Point2I size) {
        this.size.set(size);
    }

    public boolean isMouseIn() {
        Point2I globalPosition = getGlobalPosition();
        return globalPosition.moreA(Main.mouseInfo.position) && new Point2I(globalPosition).add(size).lessA(Main.mouseInfo.position);
    }

    public Point2I getMousePosition() {
        return (parent.parent == null ? new Point2I(Main.mouseInfo.position).sub(getGlobalPosition()) : parent.parent.getMousePosition().sub(getLocalPosition())).subY(Boarder.boarderHeight);
    }

    public void draw() {
        GL11.glPushMatrix();
        GL11.glTranslated(localPosition.getX(), localPosition.getY(), 0);
        doDraw();
        GL11.glPopMatrix();
    }

    public void update(updatePhase phase) {
        if (phase == updatePhase.background) {
            backgroundUpdate();
        } else if (phase == updatePhase.graphics) {
            graphicsUpdate();
        }
    }

    protected void backgroundUpdate() {}
    protected void graphicsUpdate() {}
    protected abstract void doDraw();

    public enum updatePhase {

        background, graphics,

    }

}
