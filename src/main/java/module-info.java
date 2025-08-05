module ma.enset.tp_javafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens ma.enset.tp_javafx to javafx.fxml;
    exports ma.enset.tp_javafx;
    exports ma.enset.tp_javafx.model;
    opens ma.enset.tp_javafx.model to javafx.fxml;
    exports ma.enset.tp_javafx.controller;
    opens ma.enset.tp_javafx.controller to javafx.fxml;
}