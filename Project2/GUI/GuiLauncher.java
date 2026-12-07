/*
* By Jake Escala & Alessandro Nguyen
* CS203
* Fall 26
* Project Activity #2
* Desc: This is used to set up the GUI to be launched through Launcher.java
* 
*/
package Project2.GUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GuiLauncher extends Application{
    public void start(Stage primaryStage) throws Exception {
        // Load the .fxml file
        FXMLLoader loader = new FXMLLoader(getClass().getResource("JavaFXDemo.fxml"));
        Parent file = loader.load();

        // Setting up the scene and stage
        Scene scene = new Scene(file);
        primaryStage.setTitle("CS 203 - Sorting & Searching Tester");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Launch JavaFX 
        launch(args);
    }
}
