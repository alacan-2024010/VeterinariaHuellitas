package org.alanlacan.controller;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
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
import org.alanlacan.models.Vacunaciones;
import org.alanlacan.report.GenerarReporte;

public class VacunacionController implements Initializable {
    
    @FXML private Button btnRegresar;
    @FXML private Button btnReporte;

    private ObservableList<Vacunaciones> listaVacunacion;

    @FXML private TableColumn<Vacunaciones, Integer> colCodigoVacunacion;
    @FXML private TableColumn<Vacunaciones, LocalDate> colFechaAplicacion;
    @FXML private TableColumn<Vacunaciones, String> colObservaciones;
    @FXML private TableColumn<Vacunaciones, Integer> colCodigoMascota;
    @FXML private TableColumn<Vacunaciones, Integer> colCodigoVacuna;
    @FXML private TableColumn<Vacunaciones, Integer> colCodigoVeterinario;
    @FXML private TableView<Vacunaciones> tblVacunaciones;

    @FXML private TextField txtCodigoVacunacion;
    @FXML private TextField txtObservaciones;
    @FXML private TextField txtCodigoMascota;
    @FXML private TextField txtCodigoVacuna;
    @FXML private TextField txtCodigoVeterinario;

    @FXML private DatePicker dateTimePicker;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblVacunaciones.setItems(getVacunaciones());

        colCodigoVacunacion.setCellValueFactory(new PropertyValueFactory<>("codigoVacunacion"));
        colFechaAplicacion.setCellValueFactory(new PropertyValueFactory<>("fechaAplicacion"));
        colObservaciones.setCellValueFactory(new PropertyValueFactory<>("observaciones"));
        colCodigoMascota.setCellValueFactory(new PropertyValueFactory<>("codigoMascota"));
        colCodigoVacuna.setCellValueFactory(new PropertyValueFactory<>("codigoVacuna"));
        colCodigoVeterinario.setCellValueFactory(new PropertyValueFactory<>("codigoVeterinario"));
    }

    public void mostrarDatos() {
        listaVacunacion = FXCollections.observableArrayList();

        tblVacunaciones.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoVacunacion.setText(String.valueOf(newSelection.getCodigoVacunacion()));
                dateTimePicker.setValue(newSelection.getFechaAplicacion());
                txtObservaciones.setText(newSelection.getObservaciones());
                txtCodigoMascota.setText(String.valueOf(newSelection.getCodigoMascota()));
                txtCodigoVacuna.setText(String.valueOf(newSelection.getCodigoVacuna()));
                txtCodigoVeterinario.setText(String.valueOf(newSelection.getCodigoVeterinario()));
            } else {
                txtCodigoVacunacion.clear();
                dateTimePicker.setValue(null);
                txtObservaciones.clear();
                txtCodigoMascota.clear();
                txtCodigoVacuna.clear();
                txtCodigoVeterinario.clear();
            }
        });
    }

    public ObservableList<Vacunaciones> getVacunaciones() {
        ObservableList<Vacunaciones> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_ListarVacunaciones()}");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Vacunaciones(
                    rs.getInt("codigoVacunacion"),
                    rs.getDate("fechaAplicacion").toLocalDate(),
                    rs.getString("observaciones"),
                    rs.getInt("codigoMascota"),
                    rs.getInt("codigoVacuna"),
                    rs.getInt("codigoVeterinario")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public ObservableList<Vacunaciones> buscarVacunacionPorCodigo(int codigo) {
        ObservableList<Vacunaciones> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_BuscarVacunaciones(?)}");
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Vacunaciones(
                    rs.getInt("codigoVacunacion"),
                    rs.getDate("fechaAplicacion").toLocalDate(),
                    rs.getString("observaciones"),
                    rs.getInt("codigoMascota"),
                    rs.getInt("codigoVacuna"),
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
        txtCodigoVacunacion.clear();
        dateTimePicker.setValue(null);
        txtObservaciones.clear();
        txtCodigoMascota.clear();
        txtCodigoVacuna.clear();
        txtCodigoVeterinario.clear();
        tblVacunaciones.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoVacunacion.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoVacunacion.getText());
                tblVacunaciones.setItems(buscarVacunacionPorCodigo(codigo));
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
    public void buttonAgregarVacunacion(ActionEvent event) {
        LocalDate fecha = dateTimePicker.getValue();
        String observaciones = txtObservaciones.getText().trim();
        int codigoMascota, codigoVacuna, codigoVeterinario;

        if (fecha == null || observaciones.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            codigoMascota = Integer.parseInt(txtCodigoMascota.getText().trim());
            codigoVacuna = Integer.parseInt(txtCodigoVacuna.getText().trim());
            codigoVeterinario = Integer.parseInt(txtCodigoVeterinario.getText().trim());

            if (codigoMascota < 0 || codigoVacuna < 0 || codigoVeterinario < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Vacunaciones vacunacion = new Vacunaciones();
            vacunacion.setFechaAplicacion(fecha);
            vacunacion.setObservaciones(observaciones);
            vacunacion.setCodigoMascota(codigoMascota);
            vacunacion.setCodigoVacuna(codigoVacuna);
            vacunacion.setCodigoVeterinario(codigoVeterinario);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_AgregarVacunaciones(?, ?, ?, ?, ?)}");
            stmt.setObject(1, vacunacion.getFechaAplicacion());
            stmt.setString(2, vacunacion.getObservaciones());
            stmt.setInt(3, vacunacion.getCodigoMascota());
            stmt.setInt(4, vacunacion.getCodigoVacuna());
            stmt.setInt(5, vacunacion.getCodigoVeterinario());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarVacunacion(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoVacunacion.getText().trim());
            LocalDate fecha = dateTimePicker.getValue();
            String observaciones = txtObservaciones.getText().trim();
            int codigoMascota = Integer.parseInt(txtCodigoMascota.getText().trim());
            int codigoVacuna = Integer.parseInt(txtCodigoVacuna.getText().trim());
            int codigoVeterinario = Integer.parseInt(txtCodigoVeterinario.getText().trim());

            if (fecha == null || observaciones.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (codigo < 0 || codigoMascota < 0 || codigoVacuna < 0 || codigoVeterinario < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Vacunaciones vacunacion = new Vacunaciones();
            vacunacion.setCodigoVacunacion(codigo);
            vacunacion.setFechaAplicacion(fecha);
            vacunacion.setObservaciones(observaciones);
            vacunacion.setCodigoMascota(codigoMascota);
            vacunacion.setCodigoVacuna(codigoVacuna);
            vacunacion.setCodigoVeterinario(codigoVeterinario);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarVacunaciones(?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, vacunacion.getCodigoVacunacion());
            stmt.setObject(2, vacunacion.getFechaAplicacion());
            stmt.setString(3, vacunacion.getObservaciones());
            stmt.setInt(4, vacunacion.getCodigoMascota());
            stmt.setInt(5, vacunacion.getCodigoVacuna());
            stmt.setInt(6, vacunacion.getCodigoVeterinario());
            stmt.execute();
            System.out.println("Vacunación actualizada correctamente.");
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarVacunacion(ActionEvent event) {
        Vacunaciones vacunacionSeleccionada = tblVacunaciones.getSelectionModel().getSelectedItem();

        if (vacunacionSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarVacunaciones(?)}");
                stmt.setInt(1, vacunacionSeleccionada.getCodigoVacunacion());
                stmt.execute();
                System.out.println("Vacunación eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione una vacunación de la tabla para eliminar.");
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
        GenerarReporte.mostrarReporte("ReporteDosImprimir.jasper", "Reporte De Vacunaciones", parametros);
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
