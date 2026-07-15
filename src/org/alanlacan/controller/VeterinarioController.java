package org.alanlacan.controller;
import java.io.IOException;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.alanlacan.db.Conexion;
import org.alanlacan.models.Veterinarios;


public class VeterinarioController implements Initializable{
    
    @FXML private Button btnRegresar;

    private ObservableList<Veterinarios> listaVeterinarios;

    @FXML private TableColumn<Veterinarios, Integer> colCodigoVeterinario;
    @FXML private TableColumn<Veterinarios, String> colNombreVeterinario;
    @FXML private TableColumn<Veterinarios, String> colApellidoVeterinario;
    @FXML private TableColumn<Veterinarios, String> colEspecialidadVeterinario;
    @FXML private TableColumn<Veterinarios, String> colTelefonoVeterinario;
    @FXML private TableColumn<Veterinarios, String> colCorreoVeterinario;
    @FXML private TableColumn<Veterinarios, LocalDate> colFechaIngreso;
    @FXML private TableColumn<Veterinarios, String> colEstado;
    @FXML private TableView<Veterinarios> tblVeterinario;

    @FXML private TextField txtCodigoVeterinario;
    @FXML private TextField txtNombreVeterinario;
    @FXML private TextField txtApellidoVeterinario;
    @FXML private TextField txtEspecialidadVeterinario;
    @FXML private TextField txtTelefonoVeterinario;
    @FXML private TextField txtCorreoVeterinario;

    @FXML private DatePicker dateTimePicker;

    @FXML private ComboBox<String> cmbEstado;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
        cmbEstado.getItems().addAll("Activo", "Inactivo");
    }

    public void cargarDatos() {
        tblVeterinario.setItems(getVeterinarios());

        colCodigoVeterinario.setCellValueFactory(new PropertyValueFactory<>("codigoVeterinario"));
        colNombreVeterinario.setCellValueFactory(new PropertyValueFactory<>("nombreVeterinario"));
        colApellidoVeterinario.setCellValueFactory(new PropertyValueFactory<>("apellidoVeterinario"));
        colEspecialidadVeterinario.setCellValueFactory(new PropertyValueFactory<>("especialidadVeterinario"));
        colTelefonoVeterinario.setCellValueFactory(new PropertyValueFactory<>("telefonoVeterinario"));
        colCorreoVeterinario.setCellValueFactory(new PropertyValueFactory<>("correoVeterinario"));
        colFechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
    }

    public void mostrarDatos() {
        listaVeterinarios = FXCollections.observableArrayList();

        tblVeterinario.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoVeterinario.setText(String.valueOf(newSelection.getCodigoVeterinario()));
                txtNombreVeterinario.setText(newSelection.getNombreVeterinario());
                txtApellidoVeterinario.setText(newSelection.getApellidoVeterinario());
                txtEspecialidadVeterinario.setText(newSelection.getEspecialidadVeterinario());
                txtTelefonoVeterinario.setText(newSelection.getTelefonoVeterinario());
                txtCorreoVeterinario.setText(newSelection.getCorreoVeterinario());
                dateTimePicker.setValue(newSelection.getFechaIngreso());
                cmbEstado.setValue(newSelection.getEstado());
            } else {
                txtCodigoVeterinario.clear();
                txtNombreVeterinario.clear();
                txtApellidoVeterinario.clear();
                txtEspecialidadVeterinario.clear();
                txtTelefonoVeterinario.clear();
                txtCorreoVeterinario.clear();
                dateTimePicker.setValue(null);
                cmbEstado.setValue(null);
            }
        });
    }

    public ObservableList<Veterinarios> buscarVeterinarioPorCodigo(int codigo) {
        ObservableList<Veterinarios> lista = FXCollections.observableArrayList();

        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_BuscarVeterinarios(?)}");
            cs.setInt(1, codigo);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Veterinarios(
                    rs.getInt("codigoVeterinario"),
                    rs.getString("nombreVeterinario"),
                    rs.getString("apellidoVeterinario"),
                    rs.getString("especialidadVeterinario"),
                    rs.getString("telefonoVeterinario"),
                    rs.getString("correoVeterinario"),
                    rs.getDate("fechaIngreso").toLocalDate(),
                    rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar veterinario: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Veterinarios> getVeterinarios() {
        ObservableList<Veterinarios> lista = FXCollections.observableArrayList();

        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_ListarVeterinarios()}");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Veterinarios(
                    rs.getInt("codigoVeterinario"),
                    rs.getString("nombreVeterinario"),
                    rs.getString("apellidoVeterinario"),
                    rs.getString("especialidadVeterinario"),
                    rs.getString("telefonoVeterinario"),
                    rs.getString("correoVeterinario"),
                    rs.getDate("fechaIngreso").toLocalDate(),
                    rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar veterinario: " + e.getMessage());
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoVeterinario.clear();
        txtNombreVeterinario.clear();
        txtApellidoVeterinario.clear();
        txtEspecialidadVeterinario.clear();
        txtTelefonoVeterinario.clear();
        txtCorreoVeterinario.clear();
        dateTimePicker.setValue(null);
        cmbEstado.setValue(null);
        tblVeterinario.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoVeterinario.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoVeterinario.getText());
                tblVeterinario.setItems(buscarVeterinarioPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Por favor, ingrese un código de veterinario para buscar.");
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
    public void buttonAgregarVeterinario(ActionEvent event) {
        String nombre = txtNombreVeterinario.getText().trim();
        String apellido = txtApellidoVeterinario.getText().trim();
        String especialidad = txtEspecialidadVeterinario.getText().trim();
        String telefono = txtTelefonoVeterinario.getText().trim();
        String correo = txtCorreoVeterinario.getText().trim();
        LocalDate fecha = dateTimePicker.getValue();
        String estado = cmbEstado.getValue();

        if (nombre.isEmpty() || apellido.isEmpty() || especialidad.isEmpty() || correo.isEmpty() || fecha == null || estado == null) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            if (telefono.length() > 8) {
                mostrarAlerta("El número de teléfono no debe exceder los 8 caracteres");
                return;
            }

            Veterinarios veterinario = new Veterinarios();
            veterinario.setNombreVeterinario(nombre);
            veterinario.setApellidoVeterinario(apellido);
            veterinario.setEspecialidadVeterinario(especialidad);
            veterinario.setTelefonoVeterinario(telefono);
            veterinario.setCorreoVeterinario(correo);
            veterinario.setFechaIngreso(fecha);
            veterinario.setEstado(estado);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_AgregarVeterinarios(?, ?, ?, ?, ?, ?, ?)}");
            cs.setString(1, veterinario.getNombreVeterinario());
            cs.setString(2, veterinario.getApellidoVeterinario());
            cs.setString(3, veterinario.getEspecialidadVeterinario());
            cs.setString(4, veterinario.getTelefonoVeterinario());
            cs.setString(5, veterinario.getCorreoVeterinario());
            cs.setObject(6, veterinario.getFechaIngreso());
            cs.setString(7, veterinario.getEstado());
            cs.execute();
            cargarDatos();
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarVeterinario(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoVeterinario.getText().trim());
            String nombre = txtNombreVeterinario.getText().trim();
            String apellido = txtApellidoVeterinario.getText().trim();
            String especialidad = txtEspecialidadVeterinario.getText().trim();
            String telefono = txtTelefonoVeterinario.getText().trim();
            String correo = txtCorreoVeterinario.getText().trim();
            LocalDate fecha = dateTimePicker.getValue();
            String estado = cmbEstado.getValue();

            if (codigo < 0) {
                mostrarAlerta("El código del veterinario debe ser un número positivo");
                return;
            }

            if (telefono.length() > 8) {
                mostrarAlerta("El número de teléfono no debe exceder los 8 caracteres");
                return;
            }

            if (nombre.isEmpty() || apellido.isEmpty() || especialidad.isEmpty() || correo.isEmpty() || fecha == null || estado == null) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            Veterinarios veterinario = new Veterinarios();
            veterinario.setCodigoVeterinario(codigo);
            veterinario.setNombreVeterinario(nombre);
            veterinario.setApellidoVeterinario(apellido);
            veterinario.setEspecialidadVeterinario(especialidad);
            veterinario.setTelefonoVeterinario(telefono);
            veterinario.setCorreoVeterinario(correo);
            veterinario.setFechaIngreso(fecha);
            veterinario.setEstado(estado);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_EditarVeterinarios(?, ?, ?, ?, ?, ?, ?, ?)}");
            cs.setInt(1, veterinario.getCodigoVeterinario());
            cs.setString(2, veterinario.getNombreVeterinario());
            cs.setString(3, veterinario.getApellidoVeterinario());
            cs.setString(4, veterinario.getEspecialidadVeterinario());
            cs.setString(5, veterinario.getTelefonoVeterinario());
            cs.setString(6, veterinario.getCorreoVeterinario());
            cs.setObject(7, veterinario.getFechaIngreso());
            cs.setString(8, veterinario.getEstado());
            cs.execute();
            cargarDatos();
            System.out.println("Veterinario actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El código del veterinario debe ser un número entero y el número de teléfono no debe exceder los 8 caracteres");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarVeterinario(ActionEvent event) {
        Veterinarios veterinarioSeleccionado = tblVeterinario.getSelectionModel().getSelectedItem();

        if (veterinarioSeleccionado != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarVeterinarios(?)}");
                stmt.setInt(1, veterinarioSeleccionado.getCodigoVeterinario());
                stmt.execute();

                System.out.println("Veterinario eliminado correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione un veterinario de la tabla para eliminar.");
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
