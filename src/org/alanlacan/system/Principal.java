package org.alanlacan.system;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;


public class Principal extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        try {
            // Cargar el archivo FXML
            Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/LoginVeterinaria2024010.fxml"));
            primaryStage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
            // Configurar la escena
            Scene scene = new Scene(root);

            primaryStage.setScene(scene);
            primaryStage.setTitle("Huellitas S.A.");
            primaryStage.show();
        } catch (IOException e) {
            System.out.println("Error al cargar la vista.");
        }
    }
 
    public static void main(String[] args) {
       launch(args);
    }
    
}