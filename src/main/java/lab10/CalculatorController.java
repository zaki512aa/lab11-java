package lab10;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class CalculatorController {

    @FXML
    private TextField display;

    private String currentInput = "0";
    private Double firstOperand = null;
    private String operator = null;
    private boolean startNewNumber = false;
    private boolean errorState = false;

    @FXML
    private void onDigit(ActionEvent event) {
        String digit = ((Button) event.getSource()).getText();
        inputDigit(digit);
    }

    @FXML
    private void onDot() {
        inputDot();
    }

    @FXML
    private void onOperator(ActionEvent event) {
        String op = ((Button) event.getSource()).getText();
        inputOperator(op);
    }

    @FXML
    private void onEquals() {
        calculateResult();
    }

    @FXML
    private void onClear() {
        reset();
        display.setText("0");
    }

    @FXML
    private void onBackspace() {
        if (errorState) {
            onClear();
            return;
        }
        if (startNewNumber) {
            return;
        }
        if (currentInput.length() > 1) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            if (currentInput.equals("-")) {
                currentInput = "0";
            }
        } else {
            currentInput = "0";
        }
        display.setText(currentInput);
    }

    @FXML
    private void onToggleSign() {
        if (errorState) {
            onClear();
            return;
        }
        if (currentInput.equals("0") || currentInput.equals("0.0")) {
            return;
        }
        if (currentInput.startsWith("-")) {
            currentInput = currentInput.substring(1);
        } else {
            currentInput = "-" + currentInput;
        }
        display.setText(currentInput);
    }

    // Обработка клавиатуры
    public void handleKey(KeyEvent event) {
        KeyCode code = event.getCode();
        String text = event.getText();

        if (code == KeyCode.ENTER || "=".equals(text)) {
            calculateResult();
            event.consume();
            return;
        }
        if (code == KeyCode.BACK_SPACE) {
            onBackspace();
            event.consume();
            return;
        }
        if (code == KeyCode.ESCAPE || code == KeyCode.DELETE) {
            onClear();
            event.consume();
            return;
        }

        if (text != null && text.length() == 1) {
            char ch = text.charAt(0);
            if (ch >= '0' && ch <= '9') {
                inputDigit(text);
                event.consume();
            } else if (ch == '.' || ch == ',') {
                inputDot();
                event.consume();
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                inputOperator(text);
                event.consume();
            }
        }
    }

    private void inputDigit(String digit) {
        if (errorState) {
            reset();
        }
        if (startNewNumber) {
            currentInput = digit;
            startNewNumber = false;
        } else if (currentInput.equals("0")) {
            currentInput = digit;
        } else if (currentInput.equals("-0")) {
            currentInput = "-" + digit;
        } else {
            currentInput += digit;
        }
        display.setText(currentInput);
    }

    private void inputDot() {
        if (errorState) {
            reset();
        }
        if (startNewNumber) {
            currentInput = "0.";
            startNewNumber = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        display.setText(currentInput);
    }

    private void inputOperator(String op) {
        if (errorState) {
            reset();
            display.setText("0");
            return;
        }

        // Если уже есть оператор и ввели второе число — считаем последовательно
        if (operator != null && !startNewNumber) {
            calculateResult();
            if (errorState) {
                return;
            }
        }

        firstOperand = Double.parseDouble(currentInput);
        operator = op;
        startNewNumber = true;
    }

    private void calculateResult() {
        if (errorState || operator == null || firstOperand == null) {
            return;
        }

        double secondOperand = Double.parseDouble(currentInput);
        double result;

        switch (operator) {
            case "+" -> result = firstOperand + secondOperand;
            case "-" -> result = firstOperand - secondOperand;
            case "*" -> result = firstOperand * secondOperand;
            case "/" -> {
                if (secondOperand == 0.0) {
                    reset();
                    errorState = true;
                    display.setText("Ошибка: деление на 0");
                    return;
                }
                result = firstOperand / secondOperand;
            }
            default -> {
                return;
            }
        }

        currentInput = formatNumber(result);
        display.setText(currentInput);
        firstOperand = result;
        operator = null;
        startNewNumber = true;
    }

    private String formatNumber(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    private void reset() {
        currentInput = "0";
        firstOperand = null;
        operator = null;
        startNewNumber = false;
        errorState = false;
    }
}