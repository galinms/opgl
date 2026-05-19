package org.example;

import com.yellog.point.point2.Point2I;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

public class MouseInfo {

    public MouseInfo() {
        for (int i = 0; i < 3; i++) buttons.add(new Button(i));
    }

    public final Point2I position = new Point2I(0, 0);
    public final List<Button> buttons = new ArrayList<>();
    public int scroll = 0;

    public void update() {
        position.add(Mouse.getDX(), -Mouse.getDY());
        for (Button b : buttons) b.update();
        scroll = Integer.compare(Mouse.getDWheel(), 0);
    }

    public void last() {
        scroll = 0;
    }

    public static class Button {

        public Button(int button) {
            this.button = button;
        }

        private final int button;

        public boolean isPress = false;
        public boolean isFirstTick = false;

        public void update() {
            boolean b = isPress;
            isPress = Mouse.isButtonDown(button);

            if (!isPress) {
                isFirstTick = false;
                return;
            }

            isFirstTick = !b;

        }

    }

}
