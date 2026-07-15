package org.alanlacan.controller;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.image.Image;
import javafx.stage.Stage;


public class MenuPrincipalController implements Initializable{

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }
    
    @FXML private Button btnSalir;
    @FXML private Button btnCliente;
    @FXML private Button btnVeterinario;
    @FXML private Button btnProveedor;
    @FXML private Button btnVacuna;
    @FXML private Button btnEmpleado;
    @FXML private Button btnMascota;
    @FXML private Button btnConsulta;
    @FXML private Button btnTratamiento;
    @FXML private Button btnCita;
    @FXML private Button btnVacunacion;
    @FXML private Button btnMedicamento;
    @FXML private Button btnReceta;
    @FXML private Button btnFactura;
    @FXML private Button btnCompra;
    @FXML private Hyperlink  btnInstagram;
    @FXML private Hyperlink  btnTikTok;
    @FXML private Hyperlink  btnWhatsapp;
    

    
    @FXML
    public void buttonMenu(ActionEvent event){
        if (event.getSource() == btnCliente) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Cliente2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Clientes en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnCliente.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnVeterinario) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Veterinario2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Veterinarios en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnVeterinario.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnProveedor) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Proveedor2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Proveedores en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnProveedor.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnVacuna) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Vacuna2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Vacunas en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnVacuna.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
               System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnEmpleado) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Empleado2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Empleados en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnEmpleado.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnMascota) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Mascota2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Mascotas en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnMascota.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (event.getSource() == btnConsulta) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Consulta2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Consultas en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnConsulta.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (event.getSource() == btnTratamiento) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Tratamiento2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Tratamientos en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnTratamiento.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnCita) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Cita2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Citas en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnCita.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnVacunacion) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Vacunacion2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Vacunaciones en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnVacunacion.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnMedicamento) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Medicamento2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Medicamentos en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnMedicamento.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnReceta) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Receta2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Recetas en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnReceta.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnFactura) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Factura2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Facturas en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnFactura.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        } else if (event.getSource() == btnCompra) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/Compra2024010.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Compras en Veterinaria Huellitas");
                stage.getIcons().add(new Image("/org/alanlacan/image/LOGO.png"));
                stage.show();
                
                //cerrar la ventana
                Stage primaryStage = (Stage) btnCompra.getScene().getWindow();
                primaryStage.close();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        }
            
    }
    
    @FXML 
    public void buttonRedesSociales(ActionEvent event){
        if (event.getSource() == btnInstagram) {
              try {
                java.awt.Desktop.getDesktop().browse(new java.net.URI("https://www.instagram.com/"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            }else if(event.getSource() == btnTikTok) {
              try {
                java.awt.Desktop.getDesktop().browse(new java.net.URI("https://www.tiktok.com/"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            }else if(event.getSource() == btnWhatsapp) {
              try {
                java.awt.Desktop.getDesktop().browse(new java.net.URI("https://web.whatsapp.com/"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            }
            
    }
    
    @FXML
    public void buttonSalir(ActionEvent event){
        if (event.getSource() == btnSalir) {
           Platform.exit();   
        }
    }
    
}
