package org.example.tipcalculatorfixed;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {
    private static final NumberFormat currency = NumberFormat.getCurrencyInstance();
    private static final NumberFormat percent = NumberFormat.getPercentInstance();
    private DoubleProperty billAmount = new SimpleDoubleProperty(0.0);
    private DoubleProperty tipPercentage = new SimpleDoubleProperty(0.15); // 15% default
    // GUI Controls
    @FXML
    private TextField amountTextField;

    @FXML
    private Label tipPercentageLabel;

    @FXML
    private Slider tipPercentageSlider;

    @FXML
    private TextField tipTextField;

    @FXML
    private TextField totalTextField;

    // called by FXMLLoader to initialize the controller
    public void initialize() {
        // Set up currency formatter
        currency.setRoundingMode(RoundingMode.HALF_UP);

        // Property binding
        tipPercentageLabel.textProperty().bind(
                Bindings.format("%.0f%%", tipPercentageSlider.valueProperty())
        );
        // Property Listener for Challenge
        tipPercentageSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            tipPercentage.set(newValue.doubleValue() / 100.0);
            calculateTipAndTotal();
        });

        amountTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                if (newValue.trim().isEmpty()) {
                    billAmount.set(0.0);
                } else {
                    billAmount.set(Double.parseDouble(newValue));
                }
                calculateTipAndTotal();
            } catch (NumberFormatException e) {
                billAmount.set(0.0);
                calculateTipAndTotal();
            }
        });
        calculateTipAndTotal();
    }

    // Private method to calculate and display tip and total
    private void calculateTipAndTotal() {
        try {
            BigDecimal amount = BigDecimal.valueOf(billAmount.get());
            BigDecimal tipPercent = BigDecimal.valueOf(tipPercentage.get());
            BigDecimal tip = amount.multiply(tipPercent);
            BigDecimal total = amount.add(tip);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (Exception e) {
            // Handle any calculation errors
            tipTextField.setText(currency.format(0.0));
            totalTextField.setText(currency.format(0.0));
        }
    }
}