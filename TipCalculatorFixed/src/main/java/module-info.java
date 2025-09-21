module org.example.tipcalculatorfixed {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.tipcalculatorfixed to javafx.fxml;
    exports org.example.tipcalculatorfixed;
}