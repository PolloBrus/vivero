package cl.duoc.vivero;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class App extends Application {
    @Override
    public void start (Stage stage) throws Exception {
        URL vista = App.class.getResource("/cl/duoc/vivero/view/principal-view.fxml");
        if (vista == null) {
            System.out.println("Vista principal no encontrada");
            System.exit(0);
        }
        Parent root = FXMLLoader.load(vista);
        stage.setTitle("Vivero Raices Urbanas");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
