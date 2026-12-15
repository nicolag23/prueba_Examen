package com.prueba.rubilar;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class CafeteriaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CafeteriaApplication.class.getResource("bebidas-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 620);
        stage.setTitle("Cafetería - Mantenedor de Bebidas");
        stage.setScene(scene);
        stage.show();
    }
}