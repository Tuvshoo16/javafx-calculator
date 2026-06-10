package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {

    @FXML
    private TextField txt_result;
    private double number1 = 0;
    private String operator = "";
    private boolean isStartNumber = true;

    @FXML
    void onClearClick(ActionEvent event) {
        txt_result.clear();
        number1 = 0;
        operator = "";
        isStartNumber = true;
    }

    @FXML
    void onEqualClick(ActionEvent event) {
        String currentText = txt_result.getText();
        if (operator.isEmpty() || currentText.isEmpty() || currentText.equals("Алдаа")) {
            return;
        }
        
        double number2 = Double.parseDouble(currentText);
        double result = 0;
        
        switch (operator) {
            case "+":
                result = number1 + number2;
                break;
            case "-":
                result = number1 - number2;
                break;
            case "*":
                result = number1 * number2;
                break;
            case "/":
                if (number2 == 0) {
                    txt_result.setText("Алдаа");
                    operator = "";
                    isStartNumber = true;
                    return;
                }
                result = number1 / number2;
                break;
        }
        
        displayResult(result);
        
        operator = "";
        isStartNumber = true;
    }

    @FXML
    void onNumberClick(ActionEvent event) {
        String number = ((Button)event.getSource()).getText();
        
        if (isStartNumber) {
            txt_result.setText(number);
            isStartNumber = false;
        } else {
            if (number.equals(".") && txt_result.getText().contains(".")) {
                return;
            }
            txt_result.appendText(number);
        }
    }

    @FXML
    void onOperatorClick(ActionEvent event) {
        String currentText = txt_result.getText();
        if (currentText.isEmpty() || currentText.equals("Алдаа")) {
            return;
        }

        double currentNumber = Double.parseDouble(currentText);
        String selectedOperator = ((Button)event.getSource()).getText().trim(); 
        if (selectedOperator.equals("sin") || selectedOperator.equals("cos") || 
            selectedOperator.equals("√") || selectedOperator.equals("x²")) {
            
            double result = 0;
            switch (selectedOperator) {
                case "sin":
                    result = Math.sin(Math.toRadians(currentNumber));
                    result = Math.round(result * 1e10) / 1e10; 
                    break;
                case "cos":
                    result = Math.cos(Math.toRadians(currentNumber));
                    result = Math.round(result * 1e10) / 1e10;
                    break;
                case "√":
                    if (currentNumber < 0) {
                        txt_result.setText("Алдаа");
                        isStartNumber = true;
                        return;
                    }
                    result = Math.sqrt(currentNumber);
                    break;
                case "x²":
                    result = Math.pow(currentNumber, 2);
                    break;
            }
            
            displayResult(result);
            isStartNumber = true;
            return;
        }

        number1 = currentNumber;
        operator = selectedOperator;
        isStartNumber = true;
    }

    @FXML
    void onPlusMinusClick(ActionEvent event) {
        String currentText = txt_result.getText();
        if (currentText.isEmpty() || currentText.equals("0") || currentText.equals("Алдаа")) {
            return;
        }
        
        double value = Double.parseDouble(currentText);
        value = value * -1;
        displayResult(value);
    }
    private void displayResult(double result) {
        if (result % 1 == 0) {
            txt_result.setText(String.valueOf((long) result));
        } else {
            txt_result.setText(String.valueOf(result));
        }
    }
}