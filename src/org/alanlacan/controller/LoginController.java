
package org.alanlacan.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class LoginController implements Initializable{
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }
    
    @FXML private Button btnIngresar;
    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtContraseña;
    @FXML private TextField txtMostarContraseña;
    
    
    @FXML
    public void buttonIngresar(ActionEvent event) throws IOException {
        if (event.getSource() == btnIngresar) {
            String usuario = txtUsuario.getText();
            String contrasena = txtMostarContraseña.isVisible() ? txtMostarContraseña.getText() : txtContraseña.getText();
            
            if (usuario.equals("1") && contrasena.equals("1")) {
                
                Alert alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Ingreso exitoso");
                alerta.setHeaderText(null);
                alerta.setContentText("¡Bienvenido a Huellitas S.A!");
                alerta.showAndWait();
               try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/MenuPrincipal.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Menu de Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //Cerrar la ventana de Login
                Stage primaryStage = (Stage) btnIngresar.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            } 
            }else{
                Alert alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setTitle("Error de Inicio de Sesion");
                alerta.setHeaderText(null);
                alerta.setContentText("El usuario o la contraseña son incorrectos.");
                alerta.showAndWait();
            }
            
                
    }
  }
    
    @FXML
    public void buttonMostarContraseña(ActionEvent event){
        if (txtContraseña.isVisible()) {
            txtMostarContraseña.setText(txtContraseña.getText());
            txtMostarContraseña.setVisible(true);
            txtMostarContraseña.setManaged(true);
            txtContraseña.setVisible(false);
            txtContraseña.setManaged(false);
        }else{
            txtContraseña.setText(txtMostarContraseña.getText());
            txtContraseña.setVisible(true);
            txtContraseña.setManaged(true);
            txtMostarContraseña.setVisible(false);
            txtMostarContraseña.setManaged(false);
        }
    }
}
