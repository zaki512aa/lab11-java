package lab10;

import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import geometry2d.Triangle;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapesController {

    @FXML
    private Pane canvasPane;

    @FXML
    private Canvas canvas;

    private final List<Figure> figures = new ArrayList<>();
    private final Random random = new Random();

    private Figure draggedFigure = null;
    private double lastX;
    private double lastY;

    @FXML
    private void initialize() {
        // Привязываем размер холста к размеру панели
        canvas.widthProperty().bind(canvasPane.widthProperty());
        canvas.heightProperty().bind(canvasPane.heightProperty());

        canvas.widthProperty().addListener((obs, oldVal, newVal) -> redraw());
        canvas.heightProperty().addListener((obs, oldVal, newVal) -> redraw());

        canvas.setOnMousePressed(this::onMousePressed);
        canvas.setOnMouseDragged(this::onMouseDragged);
        canvas.setOnMouseReleased(e -> draggedFigure = null);
    }

    @FXML
    private void onAddCircle() {
        double r = 20 + random.nextDouble() * 45;
        double x = r + random.nextDouble() * Math.max(1, canvas.getWidth() - 2 * r);
        double y = r + random.nextDouble() * Math.max(1, canvas.getHeight() - 2 * r);
        figures.add(new Circle(x, y, r, randomColor()));
        redraw();
    }

    @FXML
    private void onAddRectangle() {
        double w = 40 + random.nextDouble() * 80;
        double h = 40 + random.nextDouble() * 80;
        double x = random.nextDouble() * Math.max(1, canvas.getWidth() - w);
        double y = random.nextDouble() * Math.max(1, canvas.getHeight() - h);
        figures.add(new Rectangle(x, y, w, h, randomColor()));
        redraw();
    }

    @FXML
    private void onAddTriangle() {
        double side = 45 + random.nextDouble() * 75;
        double x = side / 2 + random.nextDouble() * Math.max(1, canvas.getWidth() - side);
        double y = side / 2 + random.nextDouble() * Math.max(1, canvas.getHeight() - side);
        figures.add(new Triangle(x, y, side, randomColor()));
        redraw();
    }

    @FXML
    private void onClear() {
        figures.clear();
        redraw();
    }

    private void onMousePressed(MouseEvent e) {
        double mx = e.getX();
        double my = e.getY();

        // Ищем с конца списка, чтобы брать верхнюю фигуру
        for (int i = figures.size() - 1; i >= 0; i--) {
            Figure f = figures.get(i);
            if (f.contains(mx, my)) {
                if (e.getButton() == MouseButton.PRIMARY) {
                    // Переносим в конец списка — выходит на передний план, порядок остальных сохраняется
                    figures.remove(i);
                    figures.add(f);
                    draggedFigure = f;
                    lastX = mx;
                    lastY = my;
                    redraw();
                } else if (e.getButton() == MouseButton.SECONDARY) {
                    f.setColor(randomColor());
                    redraw();
                }
                break;
            }
        }
    }

    private void onMouseDragged(MouseEvent e) {
        if (draggedFigure != null) {
            double dx = e.getX() - lastX;
            double dy = e.getY() - lastY;
            draggedFigure.move(dx, dy);
            lastX = e.getX();
            lastY = e.getY();
            redraw();
        }
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (Figure f : figures) {
            f.draw(gc);
        }
    }

    private Color randomColor() {
        return Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());
    }
}