package org.example;

import com.yellog.matrix.matrix2.Matrix2I;
import com.yellog.point.point2.Point2;
import com.yellog.point.point2.Point2I;
import org.lwjgl.LWJGLException;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.Color;

public class Main2 {
	
	public static double y(double x) {
		return Math.sin(Math.toRadians(x+d)*90);
	}
	
	static double d = 0;
	
	public static double y1(double x) {
		return Math.sin((Math.toRadians(x+d*2))*90)+2;
	}
	
	static DisplayMode mode;
	
	public static void main(String[] args) throws LWJGLException {
		load();
		center = new Point2I(mode.getWidth()/2, mode.getHeight()/2);
		while (!Display.isCloseRequested()) {
			GL11.glClear(16640);
			update();
			Display.update();
			Display.sync(60);
		}
		
		Display.destroy();
	}
	
	static Point2I center;
	static int length = 100;
	static Matrix2I matrix =  new Matrix2I(new Point2I(0, -1), new Point2I(1, 0));
	static Point2<Integer> v = new Point2I(length, length);
	static Point2<Integer> v1 = matrix.apply(v);
	
	public static void update2() {
		GL11.glBegin(GL11.GL_LINES);
		
		drawVector(v1);
				
		GL11.glEnd();
		
		d += 1;
		if (d >= 60) d = 0;
	}
	
	public static Point2I toI(Point2<Integer> v) {
		return new Point2I(v.getX(), v.getY());
	}
	
	public static void drawVector(Point2<Integer> v) {
		vertex2i(center);
		vertex2i(new Point2I(center).add(toI(v)));
	}
	
	public static void vertex2i(Point2<Integer> v) {
		GL11.glVertex2i(v.getX(), v.getY());
	}
	
	static double x1 = 0.0D, y1 = 0.0D;
	static double scale = 30D, s = 1.0D;
	static int mouseX = 0, mouseY = 0;
	
	public static void load() throws LWJGLException {
		mode = new DisplayMode(1280, 1024);
		Display.setDisplayMode(mode);
		Display.create();
		GL11.glMatrixMode(5889);
		GL11.glLoadIdentity();
		GL11.glEnable(3553);
		GL11.glEnable(3042);
		GL11.glBlendFunc(770, 771);
		GL11.glOrtho(0.0D, mode.getWidth(), mode.getHeight(), 0.0D, -1.0D, 1.0D);
		GL11.glMatrixMode(5888);
	}
	
	public static void update() {
		d += 0.1d;
		scale += Mouse.getDWheel() / 240.0D;
		if (scale == 0.0D) {
			if (s > 0.0D) {
				scale = -2.5D;
			} else {
				scale = 0.5D;
			}
		} else if (scale == -2.0D) {
			scale = 0.5D;
		}
		if (s != scale)
			s = scale;
		double a = scale;
		if (a < 0.0D) {
			a = -1.0D / a;
		} else if (a == 0.0D) {
			a = 1.0D;
		}
		if (Mouse.next() && Mouse.getEventButtonState() &&
				Mouse.getEventButton() == 2) {
			x1 -= (mouseX - mode.getWidth() / 2.0D) / a;
			y1 -= (mouseY - mode.getHeight() / 2.0D) / a;
		}
		int dx = Mouse.getDX(), dy = Mouse.getDY();
		mouseX += dx;
		mouseY -= dy;
		if (Mouse.isButtonDown(0)) {
			x1 += dx / a;
			y1 -= dy / a;
		}
		double x = x1 * a, y = y1 * a;
		Color.white.bind();
		GL11.glBegin(1);
		GL11.glVertex2d(0.0D, mode.getHeight() / 2.0D + y);
		GL11.glVertex2d(mode.getWidth(), mode.getHeight() / 2.0D + y);
		GL11.glVertex2d(mode.getWidth() / 2.0D + x, 0.0D);
		GL11.glVertex2d(mode.getWidth() / 2.0D + x, mode.getHeight());
		double i;
		for (i = mode.getWidth() / 2.0D + x; i > 0.0D; i -= 1.0D * a) {
			GL11.glVertex2d(i, mode.getHeight() / 2.0D - 5.0D + y);
			GL11.glVertex2d(i, mode.getHeight() / 2.0D + 5.0D + y);
		}
		for (i = mode.getWidth() / 2.0D + x; i < mode.getWidth(); i += 1.0D * a) {
			GL11.glVertex2d(i, mode.getHeight() / 2.0D - 5.0D + y);
			GL11.glVertex2d(i, mode.getHeight() / 2.0D + 5.0D + y);
		}
		for (i = mode.getHeight() / 2.0D + y; i > 0.0D; i -= 1.0D * a) {
			GL11.glVertex2d(mode.getWidth() / 2.0D - 5.0D + x, i);
			GL11.glVertex2d(mode.getWidth() / 2.0D + 5.0D + x, i);
		}
		for (i = mode.getHeight() / 2.0D + y; i < mode.getHeight(); i += 1.0D * a) {
			GL11.glVertex2d(mode.getWidth() / 2.0D - 5.0D + x, i);
			GL11.glVertex2d(mode.getWidth() / 2.0D + 5.0D + x, i);
		}
		GL11.glEnd();
		GL11.glBegin(0);
		for (i = -mode.getWidth() / a - x / a; i < mode.getWidth() / a - x / a; i += 0.01D / a) {
			Color.red.bind();
			GL11.glVertex2d(i * a + mode.getWidth() / 2.0D + x, -y(i) * a + y + mode.getHeight() / 2.0D);
			Color.blue.bind();
			GL11.glVertex2d(i * a + mode.getWidth() / 2.0D + x, -y1(i) * a + y + mode.getHeight() / 2.0D);
		}
		GL11.glEnd();
	}
}