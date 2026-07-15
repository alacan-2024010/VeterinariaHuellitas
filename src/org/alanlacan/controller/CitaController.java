package org.alanlacan.controller;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.scene.control.DatePicker;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.alanlacan.db.Conexion;
import org.alanlacan.models.Citas;

public class CitaController implements Initializable{
    
    @FXML private Button btnRegresar;
    
    private ObservableList<Citas> listaCitas;
    @FXML private TableColumn<Citas, Integer> colCodigoCita;
    @FXML private TableColumn<Citas, LocalDate> colFechaCita;
    @FXML private TableColumn<Citas, LocalTime> colHoraCita;
    @FXML private TableColumn<Citas, String> colMotivo;
    @FXML private TableColumn<Citas, String> colEstado;
    @FXML private TableColumn<Citas, Integer> colCodigoMascota;
    @FXML private TableColumn<Citas, Integer> colCodigoVeterinario;
    @FXML private TableView<Citas> tblTablaCita;

    @FXML private TextField txtCodigoCita;
    @FXML private TextField txtHoraCita;
    @FXML private TextField txtMotivo;
    @FXML private TextField txtCodigoMascota;
    @FXML private TextField txtCodigoVeterinario;

    @FXML private DatePicker dateTimePicker;
    @FXML private ComboBox<String> cmbEstadoCita;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
        cmbEstadoCita.getItems().addAll("Pendiente", "Completado", "Cancelado");
    }

    public void cargarDatos() {
        tblTablaCita.setItems(getCitas());

        colCodigoCita.setCellValueFactory(new PropertyValueFactory<>("codigoCita"));
        colFechaCita.setCellValueFactory(new PropertyValueFactory<>("fechaCita"));
        colHoraCita.setCellValueFactory(new PropertyValueFactory<>("horaCita"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCodigoMascota.setCellValueFactory(new PropertyValueFactory<>("codigoMascota"));
        colCodigoVeterinario.setCellValueFactory(new PropertyValueFactory<>("codigoVeterinario"));
    }

    public void mostrarDatos() {
        listaCitas = FXCollections.observableArrayList();
        tblTablaCita.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoCita.setText(String.valueOf(newSelection.getCodigoCita()));
                dateTimePicker.setValue(newSelection.getFechaCita());
                txtHoraCita.setText(newSelection.getHoraCita().toString());
                txtMotivo.setText(newSelection.getMotivo());
                cmbEstadoCita.setValue(newSelection.getEstado());
                txtCodigoMascota.setText(String.valueOf(newSelection.getCodigoMascota()));
                txtCodigoVeterinario.setText(String.valueOf(newSelection.getCodigoVeterinario()));
            } else {
                txtCodigoCita.clear();
                dateTimePicker.setValue(null);
                txtHoraCita.clear();
                txtMotivo.clear();
                cmbEstadoCita.setValue(null);
                txtCodigoMascota.clear();
                txtCodigoVeterinario.clear();
            }
        });
    }

    public ObservableList<Citas> buscarCitaPorCodigo(int codigo) {
        ObservableList<Citas> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{ call sp_BuscarCitas(?) }");
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Citas(
                    rs.getInt("codigoCita"),
                    rs.getDate("fechaCita").toLocalDate(),
                    rs.getTime("horaCita").toLocalTime(),
                    rs.getString("motivo"),
                    rs.getString("estado"),
                    rs.getInt("codigoMascota"),
                    rs.getInt("codigoVeterinario")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar la Cita: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Citas> getCitas() {
        ObservableList<Citas> lista = FXCollections.observableArrayList();
        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{ call sp_ListarCitas() }");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Citas(
                    rs.getInt("codigoCita"),
                    rs.getDate("fechaCita").toLocalDate(),
                    rs.getTime("horaCita").toLocalTime(),
                    rs.getString("motivo"),
                    rs.getString("estado"),
                    rs.getInt("codigoMascota"),
                    rs.getInt("codigoVeterinario")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoCita.clear();
        dateTimePicker.setValue(null);
        txtHoraCita.clear();
        txtMotivo.clear();
        cmbEstadoCita.setValue(null);
        txtCodigoMascota.clear();
        txtCodigoVeterinario.clear();
        tblTablaCita.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscarCita(ActionEvent event) {
        if (!txtCodigoCita.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoCita.getText());
                tblTablaCita.setItems(buscarCitaPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Por favor, ingrese un código de cita para buscar.");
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
    public void buttonAgregarCita(ActionEvent event) {
        LocalDate fecha = dateTimePicker.getValue();
        String hora = txtHoraCita.getText().trim();
        String motivo = txtMotivo.getText().trim();
        String estado = cmbEstadoCita.getValue();

        if (fecha == null || hora.isEmpty() || motivo.isEmpty() || estado == null) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            int codigoMascota = Integer.parseInt(txtCodigoMascota.getText().trim());
            int codigoVeterinario = Integer.parseInt(txtCodigoVeterinario.getText().trim());

            if (codigoMascota < 0 || codigoVeterinario < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            LocalTime horaActual = LocalTime.parse(hora, timeFormatter);

            Citas citas = new Citas();
            citas.setFechaCita(fecha);
            citas.setHoraCita(horaActual);
            citas.setMotivo(motivo);
            citas.setEstado(estado);
            citas.setCodigoMascota(codigoMascota);
            citas.setCodigoVeterinario(codigoVeterinario);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{ call sp_AgregarCitas(?, ?, ?, ?, ?, ?) }");
            stmt.setObject(1, citas.getFechaCita());
            stmt.setObject(2, citas.getHoraCita());
            stmt.setString(3, citas.getMotivo());
            stmt.setString(4, citas.getEstado());
            stmt.setInt(5, citas.getCodigoMascota());
            stmt.setInt(6, citas.getCodigoVeterinario());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarCita(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoCita.getText().trim());
            LocalDate fecha = dateTimePicker.getValue();
            String hora = txtHoraCita.getText().trim();
            String motivo = txtMotivo.getText().trim();
            String estado = cmbEstadoCita.getValue();
            int codigoMascota = Integer.parseInt(txtCodigoMascota.getText().trim());
            int codigoVeterinario = Integer.parseInt(txtCodigoVeterinario.getText().trim());

            if (fecha == null || hora.isEmpty() || motivo.isEmpty() || estado == null) {
                mostrarAlerta("Debes llenar todos los campos");
                return;
            }

            if (codigoMascota < 0 || codigoVeterinario < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            LocalTime horaActual = LocalTime.parse(hora, timeFormatter);

            Citas citas = new Citas();
            citas.setCodigoCita(codigo);
            citas.setFechaCita(fecha);
            citas.setHoraCita(horaActual);
            citas.setMotivo(motivo);
            citas.setEstado(estado);
            citas.setCodigoMascota(codigoMascota);
            citas.setCodigoVeterinario(codigoVeterinario);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{ call sp_EditarCitas(?, ?, ?, ?, ?, ?, ?) }");
            stmt.setInt(1, citas.getCodigoCita());
            stmt.setObject(2, citas.getFechaCita());
            stmt.setObject(3, citas.getHoraCita());
            stmt.setString(4, citas.getMotivo());
            stmt.setString(5, citas.getEstado());
            stmt.setInt(6, citas.getCodigoMascota());
            stmt.setInt(7, citas.getCodigoVeterinario());

            stmt.execute();
            cargarDatos();
            System.out.println("Cita actualizada correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarCita(ActionEvent event) {
        Citas citaSeleccionada = tblTablaCita.getSelectionModel().getSelectedItem();

        if (citaSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{ call sp_EliminarCitas(?) }");
                stmt.setInt(1, citaSeleccionada.getCodigoCita());
                stmt.execute();

                System.out.println("Cita eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione una cita de la tabla para eliminar.");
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
