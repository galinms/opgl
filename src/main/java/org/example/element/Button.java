package org.example.element;

import com.yellog.point.point2.Point2I;
import org.example.Textures;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;


public class Button extends Element {

    private final List<Consumer<Button>> graphicsUpdaters = new ArrayList<>();

    private final Textures texture;
    private final Textures textureAlt;

    public Button(Point2I localPosition, Point2I size, Textures texture) {
        super(localPosition, size);
        this.texture = texture;
        this.textureAlt = null;
    }

    public Button(Point2I localPosition, Point2I size, Textures texture, Textures textureAlt) {
        super(localPosition, size);
        this.texture = texture;
        this.textureAlt = textureAlt;
    }

    public void addGraphicsUpdater(Consumer<Button> func) {
        graphicsUpdaters.add(func);
    }

    @Override
    public void graphicsUpdate() {
        for (Consumer<Button> f : graphicsUpdaters) f.accept(this);

        if (isMouseIn()) isAlt = true;

    }

    @Override
    protected void backgroundUpdate() {
        if ((isAlt && !isMouseIn()) || parent.parent.isMouseOnly()) isAlt = false;
    }


    private boolean isAlt = false;

    @Override
    protected void doDraw() {

        if (isAlt && textureAlt != null) {
            textureAlt.draw2(Point2I.point0(), getSize());
            return;
        }

        texture.draw2(Point2I.point0(), getSize());

    }

}
