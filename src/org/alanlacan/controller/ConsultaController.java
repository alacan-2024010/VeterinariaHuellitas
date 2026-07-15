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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.alanlacan.db.Conexion;
import org.alanlacan.models.Consultas;

public class ConsultaController implements Initializable{
    
    @FXML private Button btnRegresar;

    private ObservableList<Consultas> listaConsultas;

    @FXML private TableColumn<Consultas, Integer> colCodigoConsulta;
    @FXML private TableColumn<Consultas, LocalDate> colFechaConsulta;
    @FXML private TableColumn<Consultas, String> colMotivo;
    @FXML private TableColumn<Consultas, String> colDiagnostico;
    @FXML private TableColumn<Consultas, String> colObservaciones;
    @FXML private TableColumn<Consultas, Integer> colCodigoMascota;
    @FXML private TableColumn<Consultas, Integer> colCodigoVeterinario;
    @FXML private TableView<Consultas> tblConsulta;

    @FXML private TextField txtCodigoConsulta;
    @FXML private TextField txtMotivo;
    @FXML private TextField txtDiagnostico;
    @FXML private TextField txtObservaciones;
    @FXML private TextField txtCodigoMascota;
    @FXML private TextField txtCodigoVeterinario;

    @FXML private DatePicker dateTimePicker;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblConsulta.setItems(getConsultas());

        colCodigoConsulta.setCellValueFactory(new PropertyValueFactory<>("codigoConsulta"));
        colFechaConsulta.setCellValueFactory(new PropertyValueFactory<>("fechaConsulta"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colDiagnostico.setCellValueFactory(new PropertyValueFactory<>("diagnostico"));
        colObservaciones.setCellValueFactory(new PropertyValueFactory<>("observaciones"));
        colCodigoMascota.setCellValueFactory(new PropertyValueFactory<>("codigoMascota"));
        colCodigoVeterinario.setCellValueFactory(new PropertyValueFactory<>("codigoVeterinario"));
    }

    public void mostrarDatos() {
        listaConsultas = FXCollections.observableArrayList();
        tblConsulta.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoConsulta.setText(String.valueOf(newSelection.getCodigoConsulta()));
                dateTimePicker.setValue(newSelection.getFechaConsulta());
                txtMotivo.setText(newSelection.getMotivo());
                txtDiagnostico.setText(newSelection.getDiagnostico());
                txtObservaciones.setText(newSelection.getObservaciones());
                txtCodigoMascota.setText(String.valueOf(newSelection.getCodigoMascota()));
                txtCodigoVeterinario.setText(String.valueOf(newSelection.getCodigoVeterinario()));
            } else {
                txtCodigoConsulta.clear();
                dateTimePicker.setValue(null);
                txtMotivo.clear();
                txtDiagnostico.clear();
                txtObservaciones.clear();
                txtCodigoMascota.clear();
                txtCodigoVeterinario.clear();
            }
        });
    }

    public ObservableList<Consultas> buscarConsultaPorCodigo(int codigo) {
        ObservableList<Consultas> lista = FXCollections.observableArrayList();
        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{call sp_BuscarConsultas(?)}");
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Consultas(
                    rs.getInt("codigoConsulta"),
                    rs.getDate("fechaConsulta").toLocalDate(),
                    rs.getString("motivo"),
                    rs.getString("diagnostico"),
                    rs.getString("observaciones"),
                    rs.getInt("codigoMascota"),
                    rs.getInt("codigoVeterinario")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar la Consulta: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Consultas> getConsultas() {
        ObservableList<Consultas> lista = FXCollections.observableArrayList();
        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{call sp_ListarConsultas()}");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Consultas(
                    rs.getInt("codigoConsulta"),
                    rs.getDate("fechaConsulta").toLocalDate(),
                    rs.getString("motivo"),
                    rs.getString("diagnostico"),
                    rs.getString("observaciones"),
                    rs.getInt("codigoMascota"),
                    rs.getInt("codigoVeterinario")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoConsulta.clear();
        dateTimePicker.setValue(null);
        txtMotivo.clear();
        txtDiagnostico.clear();
        txtObservaciones.clear();
        txtCodigoMascota.clear();
        txtCodigoVeterinario.clear();
        tblConsulta.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoConsulta.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoConsulta.getText());
                tblConsulta.setItems(buscarConsultaPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Por favor, ingrese un código de consulta para buscar.");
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
    public void buttonAgregarConsulta(ActionEvent event) {
        LocalDate fecha = dateTimePicker.getValue();
        String motivo = txtMotivo.getText().trim();
        String diagnostico = txtDiagnostico.getText().trim();
        String observaciones = txtObservaciones.getText().trim();
        int codigoMascota, codigoVeterinario;

        if (fecha == null || motivo.isEmpty() || diagnostico.isEmpty() || observaciones.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            codigoMascota = Integer.parseInt(txtCodigoMascota.getText().trim());
            codigoVeterinario = Integer.parseInt(txtCodigoVeterinario.getText().trim());

            if (codigoMascota < 0 || codigoVeterinario < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Consultas consulta = new Consultas();
            consulta.setFechaConsulta(fecha);
            consulta.setMotivo(motivo);
            consulta.setDiagnostico(diagnostico);
            consulta.setObservaciones(observaciones);
            consulta.setCodigoMascota(codigoMascota);
            consulta.setCodigoVeterinario(codigoVeterinario);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{call sp_AgregarConsultas(?, ?, ?, ?, ?, ?)}");
            stmt.setObject(1, consulta.getFechaConsulta());
            stmt.setString(2, consulta.getMotivo());
            stmt.setString(3, consulta.getDiagnostico());
            stmt.setString(4, consulta.getObservaciones());
            stmt.setInt(5, consulta.getCodigoMascota());
            stmt.setInt(6, consulta.getCodigoVeterinario());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarConsulta(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoConsulta.getText().trim());
            LocalDate fecha = dateTimePicker.getValue();
            String motivo = txtMotivo.getText().trim();
            String diagnostico = txtDiagnostico.getText().trim();
            String observaciones = txtObservaciones.getText().trim();
            int codigoMascota = Integer.parseInt(txtCodigoMascota.getText().trim());
            int codigoVeterinario = Integer.parseInt(txtCodigoVeterinario.getText().trim());

            if (fecha == null || motivo.isEmpty() || diagnostico.isEmpty() || observaciones.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (codigo < 0 || codigoMascota < 0 || codigoVeterinario < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Consultas consulta = new Consultas();
            consulta.setCodigoConsulta(codigo);
            consulta.setFechaConsulta(fecha);
            consulta.setMotivo(motivo);
            consulta.setDiagnostico(diagnostico);
            consulta.setObservaciones(observaciones);
            consulta.setCodigoMascota(codigoMascota);
            consulta.setCodigoVeterinario(codigoVeterinario);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{call sp_EditarConsultas(?, ?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, consulta.getCodigoConsulta());
            stmt.setObject(2, consulta.getFechaConsulta());
            stmt.setString(3, consulta.getMotivo());
            stmt.setString(4, consulta.getDiagnostico());
            stmt.setString(5, consulta.getObservaciones());
            stmt.setInt(6, consulta.getCodigoMascota());
            stmt.setInt(7, consulta.getCodigoVeterinario());

            stmt.execute();
            cargarDatos();
            System.out.println("Consulta actualizada correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarConsulta(ActionEvent event) {
        Consultas consultaSeleccionada = tblConsulta.getSelectionModel().getSelectedItem();

        if (consultaSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{call sp_EliminarConsultas(?)}");
                stmt.setInt(1, consultaSeleccionada.getCodigoConsulta());
                stmt.execute();

                System.out.println("Consulta eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione una consulta de la tabla para eliminar.");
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
