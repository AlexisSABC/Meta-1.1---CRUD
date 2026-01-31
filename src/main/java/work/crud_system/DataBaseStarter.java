package work.crud_system;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class DataBaseStarter extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DataBaseWindow dbWindow = new DataBaseWindow();

        Pane root = dbWindow.getRoot();
        Scene scene = new Scene(root,1200, 600);
        stage.setTitle("Taller 1 - CRUD");
        stage.setScene(scene);
        stage.show();
    }
}
