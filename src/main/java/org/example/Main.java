package org.example;

import com.yellog.point.point2.Point2I;
import org.example.element.*;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;

public class Main {

    private static Screen mainScreen;

    public static MouseInfo mouseInfo = new MouseInfo();

    public static Graphics graphics;

    public static void main(String[] args) throws LWJGLException {
        load();

        mainScreen = new Screen();

        Window w1 = new Window(new Point2I(100, 100), new Point2I(600, 600));
        Window w2 = new Window(new Point2I(200, 200), new Point2I(300, 300));

        ScreenHolder sh = new ScreenHolder(new Point2I(0, 0), new Point2I(300, 600));
        ScreenHolder sh1 = new ScreenHolder(new Point2I(300, 0), new Point2I(300, 600));

        w1.getScreen().addElement(sh);
        w1.getScreen().addElement(sh1);

        sh.getScreen().addElement(new Button(new Point2I(10, 10), new Point2I(100, 100), Textures.windowButtonExit));
        sh1.getScreen().addElement(new Button(new Point2I(10, 50), new Point2I(100, 100), Textures.windowButtonExit, Textures.windowButtonExitAlt));

        mainScreen.addWindow(w2);
        mainScreen.addWindow(w1);

        while (!Display.isCloseRequested()) {
            GL11.glClear(16640);
            GL11.glClearColor(0.1F, 0.1F, 0.1F, .8f);

            mouseInfo.update();

            update();
            draw();

            mouseInfo.last();

            Display.update();
            Display.sync(60);
        }
    }

    public static DisplayMode mode;

    public static void load() throws LWJGLException {
        mode = new DisplayMode(1280, 900);
        Display.setDisplayMode(mode);
        Display.create();
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glEnable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glOrtho(0.0D, mode.getWidth(), mode.getHeight(), 0.0D, -1.0D, 1.0D);
        GL11.glMatrixMode(5888);

        graphics = new Graphics();

    }

    private static void update() {
        mainScreen.update();
    }

    private static void draw() {
        mainScreen.draw();
    }

}
