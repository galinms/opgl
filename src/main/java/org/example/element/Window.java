package org.example.element;

import com.yellog.point.point2.Point2I;
import org.example.Main;
import org.example.Textures;
import org.lwjgl.opengl.GL11;

import static com.yellog.Utils.limit;

public class Window implements Parent {

    private final Screen screen;

    public final Boarder boarder;

    private final Point2I localPosition;
    private final Point2I size;

    protected Screen parent = null;

    private String name;

    protected boolean isMouseIn = false;

    public Window(Point2I position, Point2I size, Screen screen, String name) {
        this.localPosition = new Point2I(position);
        this.size = new Point2I(size);
        this.name = name;
        if (screen.parent != null) screen = new Screen();
        this.screen = screen;
        this.boarder = new Boarder(size.getX());
        this.boarder.parent = this.screen;
        this.screen.parent = this;

        exitButton = new Button(new Point2I(getSize().getX() - Boarder.boarderHeight, -Boarder.boarderHeight), new Point2I(20, 20), Textures.windowButtonExit, Textures.windowButtonExitAlt);
        exitButton.parent = screen;

        exitButton.addGraphicsUpdater(b -> {
            if (!b.isMouseIn()) return;
            if (!Main.mouseInfo.buttons.get(0).isFirstTick) return;
            if (parent == null) return;

            this.parent.removeWindow(this);
        });

    }

    public Window(Point2I position, Point2I size, Screen screen) {
        this(position, size, screen, "New window");
    }

    public Window(Point2I localPosition, Point2I size) {
        this(localPosition, size, new Screen());
    }

    public Window(Point2I localPosition, Point2I size, String name) {
        this(localPosition, size, new Screen(), name);
    }

    @Override
    public boolean isMouseOnly() {
        return isMouseIn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Point2I getSize() {
        return size;
    }

    private final Button exitButton;

    public Screen getScreen() {
        return screen;
    }

    public Point2I getGlobalPosition() {
        if (parent.parent != null)
            return new Point2I(parent.parent.getGlobalPosition()).add(getLocalPosition()).addY(Boarder.boarderHeight);
        return new Point2I(getLocalPosition());
    }

    public Point2I getMousePosition() {
        return (parent.parent == null ? new Point2I(Main.mouseInfo.position).sub(getGlobalPosition()) : parent.parent.getMousePosition().sub(getLocalPosition())).subY(Boarder.boarderHeight);
    }

    public Point2I getLocalPosition() {
        return localPosition;
    }

    public void update(Element.updatePhase phase) {

        switch (phase) {
            case background -> backgroundUpdate();
            case graphics -> graphicsUpdate();
        }

    }

    public void graphicsUpdate() {
        isMouseIn = true;
        exitButton.update(Element.updatePhase.graphics);

        boarder.update(Element.updatePhase.graphics);

        screen.graphicsUpdate();
    }

    protected void backgroundUpdate() {
        exitButton.backgroundUpdate();

        boarder.update(Element.updatePhase.background);
        if (boarder.isShift) shift();

        screen.update();
        isMouseIn = false;
    }

    private void shift() {
        getLocalPosition().sub(new Point2I(boarder.mousePosition).sub(getMousePosition()));

        if (parent.parent == null) {
            limit(getLocalPosition(), new Point2I(0, Main.mode.getWidth() - getSize().getX()), new Point2I(0, Main.mode.getHeight() - getSize().getY() - parent.manager.getHeight()));
            return;
        }

        limit(getLocalPosition(), new Point2I(0, this.parent.parent.getSize().getX() - getSize().getX()), new Point2I(0, this.parent.parent.getSize().getY() - getSize().getY() - Boarder.boarderHeight));
    }

    public void draw() {
        GL11.glPushMatrix();
        GL11.glTranslated(localPosition.getX(), localPosition.getY(), 0);
        doDraw();
        GL11.glPopMatrix();
    }

    protected void doDraw() {

        Textures t = Textures.baseWindow;

        t.draw(
                new Point2I(0, 0),
                new Point2I(0, 0),
                new Point2I(getSize())
        );
        t.draw(
                new Point2I(getSize().getX() - 1, 0),
                new Point2I(0, 0),
                new Point2I(1, getSize().getY())
        );
        t.draw(
                new Point2I(0, getSize().getY() - 1),
                new Point2I(0, 0),
                new Point2I(getSize().getX(), 1)
        );

        drawName();

        GL11.glTranslated(0, Boarder.boarderHeight, 0);

        exitButton.draw();

        screen.draw();

    }

    private void drawName() {
        int width = getSize().getX() - 20;
        if (Main.graphics.getWidth(name) > width) {
            int length = name.length()-1;
            String name = this.name.substring(0, length);
            while (Main.graphics.getWidth(name + "...") > width) {
                length--;
                name = name.substring(0, length);
            }
            if (name.isEmpty()) return;
            Main.graphics.drawString(name + "...", Point2I.point0());
            return;
        }

        Main.graphics.drawString(name, Point2I.point0());

    }

    public boolean isMouseIn() {
        Point2I globalPosition = getGlobalPosition();
        return globalPosition.moreA(Main.mouseInfo.position) && new Point2I(globalPosition).add(size).lessA(Main.mouseInfo.position);
    }

}
