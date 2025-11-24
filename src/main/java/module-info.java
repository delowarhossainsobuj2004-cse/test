module com.example.midterm_2420208_3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.midterm_2420208_3 to javafx.fxml;
    exports com.example.midterm_2420208_3;
}