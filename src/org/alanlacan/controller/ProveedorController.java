package org.alanlacan.controller;
import java.io.IOException;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.alanlacan.db.Conexion;
import org.alanlacan.models.Proveedores;

public class ProveedorController implements Initializable{
     
    @FXML private Button btnRegresar;

    private ObservableList<Proveedores> listaProveedores;

    @FXML private TableColumn<Proveedores, Integer> colCodigoProveedor;
    @FXML private TableColumn<Proveedores, String> colNombreProveedor;
    @FXML private TableColumn<Proveedores, String> colDireccionProveedor;
    @FXML private TableColumn<Proveedores, String> colTelefonoProveedor;
    @FXML private TableColumn<Proveedores, String> colCorreoProveedor;
    @FXML private TableView<Proveedores> tblProveedor;

    @FXML private TextField txtCodigoProveedor;
    @FXML private TextField txtNombreProveedor;
    @FXML private TextField txtDireccionProveedor;
    @FXML private TextField txtTelefonoProveedor;
    @FXML private TextField txtCorreoProveedor;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblProveedor.setItems(getProveedores());

        colCodigoProveedor.setCellValueFactory(new PropertyValueFactory<>("codigoProveedor"));
        colNombreProveedor.setCellValueFactory(new PropertyValueFactory<>("nombreProveedor"));
        colDireccionProveedor.setCellValueFactory(new PropertyValueFactory<>("direccionProveedor"));
        colTelefonoProveedor.setCellValueFactory(new PropertyValueFactory<>("telefonoProveedor"));
        colCorreoProveedor.setCellValueFactory(new PropertyValueFactory<>("correoProveedor"));
    }

    public void mostrarDatos() {
        listaProveedores = FXCollections.observableArrayList();
        tblProveedor.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoProveedor.setText(String.valueOf(newSelection.getCodigoProveedor()));
                txtNombreProveedor.setText(newSelection.getNombreProveedor());
                txtDireccionProveedor.setText(newSelection.getDireccionProveedor());
                txtTelefonoProveedor.setText(newSelection.getTelefonoProveedor());
                txtCorreoProveedor.setText(newSelection.getCorreoProveedor());
            } else {
                txtCodigoProveedor.clear();
                txtNombreProveedor.clear();
                txtDireccionProveedor.clear();
                txtTelefonoProveedor.clear();
                txtCorreoProveedor.clear();
            }
        });
    }

    public ObservableList<Proveedores> buscarProveedorPorCodigo(int codigo) {
        ObservableList<Proveedores> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_BuscarProveedores(?)}");
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Proveedores(
                    rs.getInt("codigoProveedor"),
                    rs.getString("nombreProveedor"),
                    rs.getString("direccionProveedor"),
                    rs.getString("telefonoProveedor"),
                    rs.getString("correoProveedor")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar proveedor: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Proveedores> getProveedores() {
        ObservableList<Proveedores> lista = FXCollections.observableArrayList();

        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_ListarProveedores()}");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Proveedores(
                    rs.getInt("codigoProveedor"),
                    rs.getString("nombreProveedor"),
                    rs.getString("direccionProveedor"),
                    rs.getString("telefonoProveedor"),
                    rs.getString("correoProveedor")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoProveedor.clear();
        txtNombreProveedor.clear();
        txtDireccionProveedor.clear();
        txtTelefonoProveedor.clear();
        txtCorreoProveedor.clear();
        tblProveedor.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoProveedor.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoProveedor.getText());
                tblProveedor.setItems(buscarProveedorPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Por favor, ingrese un código de proveedor para buscar.");
        }
    }

    @FXML
    public void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    public void buttonAgregarProveedor(ActionEvent event) {
        String nombre = txtNombreProveedor.getText().trim();
        String telefono = txtTelefonoProveedor.getText().trim();
        String direccion = txtDireccionProveedor.getText().trim();
        String correo = txtCorreoProveedor.getText().trim();

        if (nombre.isEmpty() || direccion.isEmpty() || correo.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            if (telefono.length() > 8) {
                mostrarAlerta("El teléfono no puede tener más de 8 dígitos");
                return;
            }

            Proveedores proveedor = new Proveedores();
            proveedor.setNombreProveedor(nombre);
            proveedor.setTelefonoProveedor(telefono);
            proveedor.setDireccionProveedor(direccion);
            proveedor.setCorreoProveedor(correo);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_AgregarProveedores(?, ?, ?, ?)}");
            stmt.setString(1, proveedor.getNombreProveedor());
            stmt.setString(2, proveedor.getDireccionProveedor());
            stmt.setString(3, proveedor.getTelefonoProveedor());
            stmt.setString(4, proveedor.getCorreoProveedor());
            stmt.execute();
            cargarDatos();
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarProveedor(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoProveedor.getText().trim());
            String nombre = txtNombreProveedor.getText().trim();
            String telefono = txtTelefonoProveedor.getText().trim();
            String direccion = txtDireccionProveedor.getText().trim();
            String correo = txtCorreoProveedor.getText().trim();

            if (telefono.length() > 8) {
                mostrarAlerta("El teléfono no puede tener más de 8 dígitos");
                return;
            }

            if (nombre.isEmpty() || direccion.isEmpty() || correo.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            Proveedores proveedor = new Proveedores();
            proveedor.setCodigoProveedor(codigo);
            proveedor.setNombreProveedor(nombre);
            proveedor.setTelefonoProveedor(telefono);
            proveedor.setDireccionProveedor(direccion);
            proveedor.setCorreoProveedor(correo);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarProveedores(?, ?, ?, ?, ?)}");
            stmt.setInt(1, proveedor.getCodigoProveedor());
            stmt.setString(2, proveedor.getNombreProveedor());
            stmt.setString(3, proveedor.getDireccionProveedor());
            stmt.setString(4, proveedor.getTelefonoProveedor());
            stmt.setString(5, proveedor.getCorreoProveedor());
            stmt.execute();
            cargarDatos();
            System.out.println("Proveedor actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El código del proveedor debe ser un número");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a ingresar");
        }
    }

    @FXML
    public void buttonEliminarProveedor(ActionEvent event) {
        Proveedores proveedorSeleccionado = tblProveedor.getSelectionModel().getSelectedItem();

        if (proveedorSeleccionado != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarProveedores(?)}");
                stmt.setInt(1, proveedorSeleccionado.getCodigoProveedor());
                stmt.execute();

                System.out.println("Proveedor eliminado correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione un Proveedor de la tabla para eliminar.");
        }
    }

    @FXML
    public void buttonRegresar(ActionEvent event) {
        if (event.getSource() == btnRegresar) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/org/alanlacan/view/MenuPrincipal.fxml"));
                Stage primaryStage = (Stage) btnRegresar.getScene().getWindow();
                Scene scene = new Scene(root);
                primaryStage.setScene(scene);
                primaryStage.show();
            } catch (IOException e) {
                System.out.println("Error al cargar la Vista");
            }
        }
    }
    
}
