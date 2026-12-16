module cl.duoc.vivero {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens cl.duoc.vivero to javafx.fxml;
    opens cl.duoc.vivero.controller to javafx.fxml;
    opens cl.duoc.vivero.model to javafx.base;
    exports cl.duoc.vivero;
}