module cl.duoc.vivero {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens cl.duoc.vivero to javafx.fxml;
    exports cl.duoc.vivero;
}