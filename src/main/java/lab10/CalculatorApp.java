package lab10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class CalculatorApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lab10/calculator.fxml"));
        Scene scene = new Scene(loader.load());

        CalculatorController controller = loader.getController();
        // Перехватываем клавиши до кнопок, чтобы Enter не нажимал последнюю кнопку
        scene.addEventFilter(KeyEvent.KEY_PRESSED, controller::handleKey);

        stage.setTitle("Калькулятор — КБ-251");
        stage.setScene(scene);
        stage.setMinWidth(260);
        stage.setMinHeight(340);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}