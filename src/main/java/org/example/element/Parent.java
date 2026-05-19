package org.example.element;

import com.yellog.point.point2.Point2I;

public interface Parent {

    Point2I getLocalPosition();
    Point2I getGlobalPosition();
    Point2I getMousePosition();
    Point2I getSize();

    boolean isMouseOnly();

}
