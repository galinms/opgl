package org.example;

import com.yellog.EFiles;
import com.yellog.point.point2.Point2I;
import org.newdawn.slick.opengl.Texture;
import org.newdawn.slick.opengl.TextureLoader;

import java.io.FileInputStream;
import java.io.IOException;

public enum Textures {

    baseWindow("base", Type.window),
    windowButtonExit("exit", Type.button),
    windowButtonExitAlt("exitAlt", Type.button)

    ;

    private final Type type;
    private final String name;

    private Texture texture;

    public Texture getTexture() {
        return texture;
    }

    Textures(String name, Type type) {
        this.type = type;
        this.name = name;
        load();
    }

    private void load() {
        try {
            this.texture = TextureLoader.getTexture("PNG", new FileInputStream(EFiles.getProjectPath() + "engine\\textures\\" + type.name() + "\\" + name + ".png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Point2I cord, Point2I size) {
        draw(cord, new Point2I(0, 0), size);
    }

    public void draw(Point2I cord, Point2I cord2, Point2I size) {
        draw(cord, cord2, size, size);
    }

    public void draw(Point2I cord, Point2I cord2, Point2I size, Point2I size2) {
        Main.graphics.drawTexture(cord, cord2, size, size2, this.texture);
    }

    public void draw2(Point2I cord, Point2I size) {
        Main.graphics.drawTexture2(cord, size, this.texture);
    }

    enum Type {

        window, button, element

    }

}
