package org.example.element;

import com.yellog.Utils;
import com.yellog.point.point2.Point2I;
import org.example.Main;
import org.example.Textures;

public class WindowManager extends Element {

    public WindowManager(int sizeY) {
        super(new Point2I(0, Main.mode.getHeight() - sizeY), new Point2I(Main.mode.getWidth(), sizeY));
        setHeight(sizeY);
    }

    public WindowManager() {
        this(20);
    }

    private static final Point2I heightLimit = new Point2I(20, 40);

    private int height = 20;

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = Utils.limit(height, heightLimit);
    }

    @Override
    protected void doDraw() {
        Textures t = Textures.baseWindow;
        Point2I size = getSize();
        t.draw(
                new Point2I(0, 0),
                new Point2I(0, 20),
                size,
                size
        );

    }
}
