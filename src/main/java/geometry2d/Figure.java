package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class Figure {
    protected double x;
    protected double y;
    protected Color color;

    public Figure(double x, double y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public abstract double area();
    public abstract double perimeter();
    public abstract void draw(GraphicsContext gc);
    public abstract boolean contains(double px, double py);

    public void move(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}