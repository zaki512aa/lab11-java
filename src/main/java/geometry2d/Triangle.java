package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Triangle extends Figure {
    private final double side;

    public Triangle(double x, double y, double side, Color color) {
        super(x, y, color);
        this.side = side;
    }

    private double height() {
        return side * Math.sqrt(3) / 2.0;
    }

    @Override
    public double area() {
        return side * height() / 2.0;
    }

    @Override
    public double perimeter() {
        return 3 * side;
    }

    @Override
    public void draw(GraphicsContext gc) {
        double h = height();
        double[] xs = { x, x - side / 2.0, x + side / 2.0 };
        double[] ys = { y - h / 2.0, y + h / 2.0, y + h / 2.0 };

        gc.setFill(color);
        gc.fillPolygon(xs, ys, 3);
        gc.setStroke(Color.BLACK);
        gc.strokePolygon(xs, ys, 3);
    }

    @Override
    public boolean contains(double px, double py) {
        double h = height();
        double x1 = x, y1 = y - h / 2.0;
        double x2 = x - side / 2.0, y2 = y + h / 2.0;
        double x3 = x + side / 2.0, y3 = y + h / 2.0;

        // Проверка через векторное произведение (лежит ли точка по одну сторону от всех рёбер)
        double d1 = sign(px, py, x1, y1, x2, y2);
        double d2 = sign(px, py, x2, y2, x3, y3);
        double d3 = sign(px, py, x3, y3, x1, y1);

        boolean hasNeg = (d1 < 0) || (d2 < 0) || (d3 < 0);
        boolean hasPos = (d1 > 0) || (d2 > 0) || (d3 > 0);
        return !(hasNeg && hasPos);
    }

    private double sign(double px, double py, double ax, double ay, double bx, double by) {
        return (px - bx) * (ay - by) - (ax - bx) * (py - by);
    }
}