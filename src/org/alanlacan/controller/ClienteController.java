package org.alanlacan.controller;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import org.alanlacan.db.Conexion;
import org.alanlacan.models.Clientes;
import org.alanlacan.report.GenerarReporte;
;

public class ClienteController implements Initializable{
    
    @FXML private Button btnRegresar;
    @FXML private Button btnReporte;

    private ObservableList<Clientes> listaClientes;

    @FXML private TableColumn<Clientes, Integer> colCodigoCliente;
    @FXML private TableColumn<Clientes, String> colNombreCliente;
    @FXML private TableColumn<Clientes, String> colApellidoCliente;
    @FXML private TableColumn<Clientes, String> colTelefonoCliente;
    @FXML private TableColumn<Clientes, String> colDireccionCliente;
    @FXML private TableColumn<Clientes, String> colCorreoCliente;
    @FXML private TableColumn<Clientes, LocalDate> colFechaRegistro;
    @FXML private TableView<Clientes> tblCliente;

    @FXML private TextField txtCodigoCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtApellidoCliente;
    @FXML private TextField txtTelefonoCliente;
    @FXML private TextField txtDireccionCliente;
    @FXML private TextField txtCorreoCliente;

    @FXML private DatePicker dateTimePicker;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblCliente.setItems(getClientes());

        colCodigoCliente.setCellValueFactory(new PropertyValueFactory<>("codigoCliente"));
        colNombreCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colApellidoCliente.setCellValueFactory(new PropertyValueFactory<>("apellidoCliente"));
        colTelefonoCliente.setCellValueFactory(new PropertyValueFactory<>("telefonoCliente"));
        colDireccionCliente.setCellValueFactory(new PropertyValueFactory<>("direccionCliente"));
        colCorreoCliente.setCellValueFactory(new PropertyValueFactory<>("correoCliente"));
        colFechaRegistro.setCellValueFactory(new PropertyValueFactory<>("fechaRegistro"));
    }

    public void mostrarDatos() {
        listaClientes = FXCollections.observableArrayList();
        tblCliente.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoCliente.setText(String.valueOf(newSelection.getCodigoCliente()));
                txtNombreCliente.setText(newSelection.getNombreCliente());
                txtApellidoCliente.setText(newSelection.getApellidoCliente());
                txtDireccionCliente.setText(newSelection.getDireccionCliente());
                txtTelefonoCliente.setText(newSelection.getTelefonoCliente());
                txtCorreoCliente.setText(newSelection.getCorreoCliente());
                dateTimePicker.setValue(newSelection.getFechaRegistro());
            } else {
                txtCodigoCliente.clear();
                txtNombreCliente.clear();
                txtApellidoCliente.clear();
                txtDireccionCliente.clear();
                txtTelefonoCliente.clear();
                txtCorreoCliente.clear();
                dateTimePicker.setValue(null);
            }
        });
    }

    public ObservableList<Clientes> buscarClientePorCodigo(int codigo) {
        ObservableList<Clientes> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_BuscarClientes(?)}");
            cs.setInt(1, codigo);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Clientes(
                    rs.getInt("codigoCliente"),
                    rs.getString("nombreCliente"),
                    rs.getString("apellidoCliente"),
                    rs.getString("telefonoCliente"),
                    rs.getString("direccionCliente"),
                    rs.getString("correoCliente"),
                    rs.getDate("fechaRegistro").toLocalDate()
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar cliente: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Clientes> getClientes() {
        ObservableList<Clientes> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_ListarClientes()}");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Clientes(
                    rs.getInt("codigoCliente"),
                    rs.getString("nombreCliente"),
                    rs.getString("apellidoCliente"),
                    rs.getString("telefonoCliente"),
                    rs.getString("direccionCliente"),
                    rs.getString("correoCliente"),
                    rs.getDate("fechaRegistro").toLocalDate()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoCliente.clear();
        txtNombreCliente.clear();
        txtApellidoCliente.clear();
        txtDireccionCliente.clear();
        txtTelefonoCliente.clear();
        txtCorreoCliente.clear();
        dateTimePicker.setValue(null);
        tblCliente.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoCliente.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoCliente.getText());
                tblCliente.setItems(buscarClientePorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Por favor, ingrese un código de cliente para buscar.");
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
    public void buttonAgregarCliente(ActionEvent event) {
        String nombre = txtNombreCliente.getText().trim();
        String apellido = txtApellidoCliente.getText().trim();
        String telefono = txtTelefonoCliente.getText().trim();
        String direccion = txtDireccionCliente.getText().trim();
        String correo = txtCorreoCliente.getText().trim();
        LocalDate fecha = dateTimePicker.getValue();

        if (nombre.isEmpty() || apellido.isEmpty() || direccion.isEmpty() || correo.isEmpty() || fecha == null) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            if (telefono.length() > 8) {
                mostrarAlerta("El número de teléfono no debe exceder los 8 caracteres");
                return;
            }

            Clientes cliente = new Clientes();
            cliente.setNombreCliente(nombre);
            cliente.setApellidoCliente(apellido);
            cliente.setTelefonoCliente(telefono);
            cliente.setDireccionCliente(direccion);
            cliente.setCorreoCliente(correo);
            cliente.setFechaRegistro(fecha);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{call sp_AgregarClientes(?, ?, ?, ?, ?, ?)}");
            cs.setString(1, cliente.getNombreCliente());
            cs.setString(2, cliente.getApellidoCliente());
            cs.setString(3, cliente.getTelefonoCliente());
            cs.setString(4, cliente.getDireccionCliente());
            cs.setString(5, cliente.getCorreoCliente());
            cs.setObject(6, cliente.getFechaRegistro());
            cs.execute();
            cargarDatos();
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarCliente(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoCliente.getText().trim());
            String nombre = txtNombreCliente.getText().trim();
            String apellido = txtApellidoCliente.getText().trim();
            String telefono = txtTelefonoCliente.getText().trim();
            String direccion = txtDireccionCliente.getText().trim();
            String correo = txtCorreoCliente.getText().trim();
            LocalDate fecha = dateTimePicker.getValue();

            if (telefono.length() > 8) {
                mostrarAlerta("El número de teléfono no debe exceder los 8 caracteres");
                return;
            }

            if (nombre.isEmpty() || apellido.isEmpty() || direccion.isEmpty() || correo.isEmpty() || fecha == null) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            Clientes cliente = new Clientes();
            cliente.setCodigoCliente(codigo);
            cliente.setNombreCliente(nombre);
            cliente.setApellidoCliente(apellido);
            cliente.setTelefonoCliente(telefono);
            cliente.setDireccionCliente(direccion);
            cliente.setCorreoCliente(correo);
            cliente.setFechaRegistro(fecha);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{call sp_EditarClientes(?, ?, ?, ?, ?, ?, ?)}");
            cs.setInt(1, cliente.getCodigoCliente());
            cs.setString(2, cliente.getNombreCliente());
            cs.setString(3, cliente.getApellidoCliente());
            cs.setString(4, cliente.getTelefonoCliente());
            cs.setString(5, cliente.getDireccionCliente());
            cs.setString(6, cliente.getCorreoCliente());
            cs.setObject(7, cliente.getFechaRegistro());

            cs.execute();
            cargarDatos();
            System.out.println("Cliente actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El código del cliente debe ser un número entero");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarCliente(ActionEvent event) {
        Clientes clienteSeleccionado = tblCliente.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{call sp_EliminarClientes(?)}");
                stmt.setInt(1, clienteSeleccionado.getCodigoCliente());
                stmt.execute();

                System.out.println("Cliente eliminado correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione un cliente de la tabla para eliminar.");
        }
    }

    @FXML
    public void generarReporte() {
        JOptionPane.showMessageDialog(null, "Su Reporte está listo");
        imprimirReporte();
    }

    @FXML
    public void imprimirReporte() {
        Map<String, Object> parametros = new HashMap<>();
        GenerarReporte.mostrarReporte("ReporteClientes.jasper", "Reporte Clientes", parametros);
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
