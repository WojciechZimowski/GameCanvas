package org.example.gamecanvas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {


    public static void main(String[] args) {
 launch(args);
}

    @Override
    public void start(Stage stage) throws Exception {
        GameCanvas gameCanvas = new GameCanvas(800,600);
        gameCanvas.loadLevel();


        StackPane root = new StackPane(gameCanvas);
        Scene scene = new Scene(root);

        stage.setTitle("Game Canvas");
        stage.setScene(scene);
        stage.show();

    }
}
