module co.edu.uniquindio.poo.cafeteriafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.poo.cafeteriafx to javafx.fxml;
    exports co.edu.uniquindio.poo.cafeteriafx;
}