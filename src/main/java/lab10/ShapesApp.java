package lab10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ShapesApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lab10/shapes.fxml"));
        Scene scene = new Scene(loader.load());

        stage.setTitle("Геометрические фигуры — КБ-251");
        stage.setScene(scene);
        stage.setMinWidth(420);
        stage.setMinHeight(320);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}