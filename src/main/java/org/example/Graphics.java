package org.example;

import com.yellog.point.point2.Point2I;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.Color;
import org.newdawn.slick.TrueTypeFont;
import org.newdawn.slick.opengl.Texture;
import org.newdawn.slick.opengl.TextureImpl;

import java.awt.*;

public final class Graphics {

    private static TrueTypeFont font;

    Graphics() {
        font = new TrueTypeFont(new Font("Times New Roman", Font.BOLD, 16), false);
    }

    public void drawString(String text, Point2I position, Color color) {
        GL11.glEnable(3042);
        font.drawString(position.getX(), position.getY(), text, color);
        GL11.glDisable(3042);
    }

    public void drawString(String text, Point2I position) {
        this.drawString(text, position, Color.white);
    }

    public void drawTexture(Point2I cord, Point2I size, Texture texture) {
        drawTexture(cord, new Point2I(0, 0), size, texture);
    }

    public void drawTexture(Point2I cord, Point2I cord2, Point2I size, Texture texture) {
        drawTexture(cord, cord2, size, size, texture);
    }

    public int getWidth(String text) {
        return font.getWidth(text);
    }

    public void drawTexture(Point2I cord, Point2I cord2, Point2I size, Point2I size2, Texture texture) {
        texture.bind();
        GL11.glTexParameterf(3553, 10241, 9728.0F);
        GL11.glTexParameterf(3553, 10240, 9728.0F);
        double width = texture.getTextureWidth(), height = texture.getTextureHeight();
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBegin(7);

        GL11.glTexCoord2d(cord2.getX() / width, cord2.getY() / height);
        GL11.glVertex2d(cord.getX(), cord.getY());

        GL11.glTexCoord2d((cord2.getX() + size2.getX()) / width, cord2.getY() / height);
        GL11.glVertex2d((cord.getX() + size.getX()), cord.getY());

        GL11.glTexCoord2d((cord2.getX() + size2.getX()) / width, (cord2.getY() + size2.getY()) / height);
        GL11.glVertex2d((cord.getX() + size.getX()), (cord.getY() + size.getY()));

        GL11.glTexCoord2d(cord2.getX() / width, (cord2.getY() + size2.getY()) / height);
        GL11.glVertex2d(cord.getX(), (cord.getY() + size.getY()));

        GL11.glEnd();
        GL11.glDisable(GL11.GL_BLEND);
        TextureImpl.bindNone();
    }

    public void drawTexture2(Point2I cord, Point2I size, Texture texture) {
        texture.bind();
        GL11.glTexParameterf(3553, 10241, 9728.0F);
        GL11.glTexParameterf(3553, 10240, 9728.0F);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBegin(7);

        GL11.glTexCoord2d(0, 0);
        GL11.glVertex2d(cord.getX(), cord.getY());

        GL11.glTexCoord2d(1, 0);
        GL11.glVertex2d((cord.getX() + size.getX()), cord.getY());

        GL11.glTexCoord2d(1, 1);
        GL11.glVertex2d((cord.getX() + size.getX()), (cord.getY() + size.getY()));

        GL11.glTexCoord2d(0, 1);
        GL11.glVertex2d(cord.getX(), (cord.getY() + size.getY()));

        GL11.glEnd();
        GL11.glDisable(GL11.GL_BLEND);
        TextureImpl.bindNone();
    }

}
