package org.alanlacan.controller;
import java.io.IOException;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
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
import org.alanlacan.models.Empleados;

public class EmpleadoController implements Initializable{
    
     @FXML private Button btnRegresar;

    private ObservableList<Empleados> listaEmpleados;

    @FXML private TableColumn<Empleados, Integer> colCodigoEmpleado;
    @FXML private TableColumn<Empleados, String> colNombreEmpleado;
    @FXML private TableColumn<Empleados, String> colApellidoEmpleado;
    @FXML private TableColumn<Empleados, String> colCargoEmpleado;
    @FXML private TableColumn<Empleados, String> colTelefonoEmpleado;
    @FXML private TableColumn<Empleados, String> colCorreoEmpleado;
    @FXML private TableView<Empleados> tblEmpleado;

    @FXML private TextField txtCodigoEmpleado;
    @FXML private TextField txtNombreEmpleado;
    @FXML private TextField txtApellidoEmpleado;
    @FXML private TextField txtCargoEmpleado;
    @FXML private TextField txtTelefonoEmpleado;
    @FXML private TextField txtCorreoEmpleado;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblEmpleado.setItems(getEmpleados());

        colCodigoEmpleado.setCellValueFactory(new PropertyValueFactory<>("codigoEmpleado"));
        colNombreEmpleado.setCellValueFactory(new PropertyValueFactory<>("nombreEmpleado"));
        colApellidoEmpleado.setCellValueFactory(new PropertyValueFactory<>("apellidoEmpleado"));
        colCargoEmpleado.setCellValueFactory(new PropertyValueFactory<>("cargoEmpleado"));
        colTelefonoEmpleado.setCellValueFactory(new PropertyValueFactory<>("telefonoEmpleado"));
        colCorreoEmpleado.setCellValueFactory(new PropertyValueFactory<>("correoEmpleado"));
    }

    public void mostrarDatos() {
        tblEmpleado.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoEmpleado.setText(String.valueOf(newSelection.getCodigoEmpleado()));
                txtNombreEmpleado.setText(newSelection.getNombreEmpleado());
                txtApellidoEmpleado.setText(newSelection.getApellidoEmpleado());
                txtCargoEmpleado.setText(newSelection.getCargoEmpleado());
                txtTelefonoEmpleado.setText(newSelection.getTelefonoEmpleado());
                txtCorreoEmpleado.setText(newSelection.getCorreoEmpleado());
            } else {
                txtCodigoEmpleado.clear();
                txtNombreEmpleado.clear();
                txtApellidoEmpleado.clear();
                txtCargoEmpleado.clear();
                txtTelefonoEmpleado.clear();
                txtCorreoEmpleado.clear();
            }
        });
    }

    public ObservableList<Empleados> buscarEmpleadoPorCodigo(int codigo) {
        ObservableList<Empleados> lista = FXCollections.observableArrayList();
        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement cs = conn.prepareCall("{CALL sp_BuscarEmpleados(?)}");
            cs.setInt(1, codigo);
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                lista.add(new Empleados(
                    rs.getInt("codigoEmpleado"),
                    rs.getString("nombreEmpleado"),
                    rs.getString("apellidoEmpleado"),
                    rs.getString("cargo"),
                    rs.getString("telefonoEmpleado"),
                    rs.getString("correoEmpleado")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public ObservableList<Empleados> getEmpleados() {
        ObservableList<Empleados> lista = FXCollections.observableArrayList();
        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_ListarEmpleados()}");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(new Empleados(
                    rs.getInt("codigoEmpleado"),
                    rs.getString("nombreEmpleado"),
                    rs.getString("apellidoEmpleado"),
                    rs.getString("cargo"),
                    rs.getString("telefonoEmpleado"),
                    rs.getString("correoEmpleado")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    private void buttonLimpiar(ActionEvent event) {
        txtCodigoEmpleado.clear();
        txtNombreEmpleado.clear();
        txtApellidoEmpleado.clear();
        txtCargoEmpleado.clear();
        txtTelefonoEmpleado.clear();
        txtCorreoEmpleado.clear();
        tblEmpleado.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoEmpleado.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoEmpleado.getText());
                tblEmpleado.setItems(buscarEmpleadoPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("Código inválido.");
            }
        } else {
            cargarDatos();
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
    public void buttonAgregarEmpleado(ActionEvent event) {
        String nombre = txtNombreEmpleado.getText().trim();
        String apellido = txtApellidoEmpleado.getText().trim();
        String cargo = txtCargoEmpleado.getText().trim();
        String telefono = txtTelefonoEmpleado.getText().trim();
        String correo = txtCorreoEmpleado.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || cargo.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        Empleados empleado = new Empleados();
        empleado.setNombreEmpleado(nombre);
        empleado.setApellidoEmpleado(apellido);
        empleado.setCargoEmpleado(cargo);
        empleado.setTelefonoEmpleado(telefono);
        empleado.setCorreoEmpleado(correo);

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_AgregarEmpleados(?, ?, ?, ?, ?)}");
            stmt.setString(1, empleado.getNombreEmpleado());
            stmt.setString(2, empleado.getApellidoEmpleado());
            stmt.setString(3, empleado.getCargoEmpleado());
            stmt.setString(4, empleado.getTelefonoEmpleado());
            stmt.setString(5, empleado.getCorreoEmpleado());
            stmt.execute();
            cargarDatos();
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarEmpleado(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoEmpleado.getText().trim());
            String nombre = txtNombreEmpleado.getText().trim();
            String apellido = txtApellidoEmpleado.getText().trim();
            String cargo = txtCargoEmpleado.getText().trim();
            String telefono = txtTelefonoEmpleado.getText().trim();
            String correo = txtCorreoEmpleado.getText().trim();

            if (nombre.isEmpty() || apellido.isEmpty() || cargo.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (codigo < 0) {
                mostrarAlerta("El código de empleado debe ser positivo");
                return;
            }

            Empleados empleado = new Empleados();
            empleado.setCodigoEmpleado(codigo);
            empleado.setNombreEmpleado(nombre);
            empleado.setApellidoEmpleado(apellido);
            empleado.setCargoEmpleado(cargo);
            empleado.setTelefonoEmpleado(telefono);
            empleado.setCorreoEmpleado(correo);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarEmpleados(?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, empleado.getCodigoEmpleado());
            stmt.setString(2, empleado.getNombreEmpleado());
            stmt.setString(3, empleado.getApellidoEmpleado());
            stmt.setString(4, empleado.getCargoEmpleado());
            stmt.setString(5, empleado.getTelefonoEmpleado());
            stmt.setString(6, empleado.getCorreoEmpleado());
            stmt.execute();
            cargarDatos();
            System.out.println("Empleado actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El código del empleado debe ser un número entero");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarEmpleado(ActionEvent event) {
        Empleados seleccionado = tblEmpleado.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarEmpleados(?)}");
                stmt.setInt(1, seleccionado.getCodigoEmpleado());
                stmt.execute();
                System.out.println("Empleado eliminado correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Seleccione un empleado para eliminar.");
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
