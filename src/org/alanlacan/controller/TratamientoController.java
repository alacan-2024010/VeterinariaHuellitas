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
import org.alanlacan.models.Tratamientos;

public class TratamientoController implements Initializable {
    
    @FXML private Button btnRegresar;

    private ObservableList<Tratamientos> listaTratamientos;

    @FXML private TableColumn<Tratamientos, Integer> colCodigoTratamiento;
    @FXML private TableColumn<Tratamientos, String> colDescripcion;
    @FXML private TableColumn<Tratamientos, LocalDate> colFechaInicio;
    @FXML private TableColumn<Tratamientos, LocalDate> colFechaFin;
    @FXML private TableColumn<Tratamientos, String> colMedicamentosIndicados;
    @FXML private TableColumn<Tratamientos, Integer> colCodigoConsulta;
    @FXML private TableView<Tratamientos> tblTratamiento;

    @FXML private TextField txtCodigoTratamiento;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtMedicamentosIndicados;
    @FXML private TextField txtCodigoConsulta;

    @FXML private DatePicker dateTimePickerInicio;
    @FXML private DatePicker dateTimePickerFin;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblTratamiento.setItems(getTratamientos());

        colCodigoTratamiento.setCellValueFactory(new PropertyValueFactory<>("codigoTratamiento"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colFechaInicio.setCellValueFactory(new PropertyValueFactory<>("fechaInicio"));
        colFechaFin.setCellValueFactory(new PropertyValueFactory<>("fechaFin"));
        colMedicamentosIndicados.setCellValueFactory(new PropertyValueFactory<>("medicamentosIndicados"));
        colCodigoConsulta.setCellValueFactory(new PropertyValueFactory<>("codigoConsulta"));
    }

    public void mostrarDatos() {
        listaTratamientos = FXCollections.observableArrayList();

        tblTratamiento.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoTratamiento.setText(String.valueOf(newSelection.getCodigoTratamiento()));
                txtDescripcion.setText(newSelection.getDescripcion());
                dateTimePickerInicio.setValue(newSelection.getFechaInicio());
                dateTimePickerFin.setValue(newSelection.getFechaFin());
                txtMedicamentosIndicados.setText(newSelection.getMedicamentosIndicados());
                txtCodigoConsulta.setText(String.valueOf(newSelection.getCodigoConsulta()));
            } else {
                txtCodigoTratamiento.clear();
                txtDescripcion.clear();
                dateTimePickerInicio.setValue(null);
                dateTimePickerFin.setValue(null);
                txtMedicamentosIndicados.clear();
                txtCodigoConsulta.clear();
            }
        });
    }

    public ObservableList<Tratamientos> buscarTratamientoPorCodigo(int codigo) {
        ObservableList<Tratamientos> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_BuscarTratamientos(?)}");
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Tratamientos(
                    rs.getInt("codigoTratamiento"),
                    rs.getString("descripcion"),
                    rs.getDate("fechaInicio").toLocalDate(),
                    rs.getDate("fechaFin").toLocalDate(),
                    rs.getString("medicamentosIndicados"),
                    rs.getInt("codigoConsulta")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar tratamiento: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Tratamientos> getTratamientos() {
        ObservableList<Tratamientos> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_ListarTratamientos()}");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Tratamientos(
                    rs.getInt("codigoTratamiento"),
                    rs.getString("descripcion"),
                    rs.getDate("fechaInicio").toLocalDate(),
                    rs.getDate("fechaFin").toLocalDate(),
                    rs.getString("medicamentosIndicados"),
                    rs.getInt("codigoConsulta")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoTratamiento.clear();
        txtDescripcion.clear();
        dateTimePickerInicio.setValue(null);
        dateTimePickerFin.setValue(null);
        txtMedicamentosIndicados.clear();
        txtCodigoConsulta.clear();
        tblTratamiento.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoTratamiento.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoTratamiento.getText());
                tblTratamiento.setItems(buscarTratamientoPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Por favor, ingrese un código de tratamiento para buscar.");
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
    public void buttonAgregarTratamiento(ActionEvent event) {
        String descripcion = txtDescripcion.getText().trim();
        LocalDate fechaInicio = dateTimePickerInicio.getValue();
        LocalDate fechaFin = dateTimePickerFin.getValue();
        String medicamentosIndicados = txtMedicamentosIndicados.getText().trim();
        int codigoConsulta;

        if (fechaInicio == null || descripcion.isEmpty() || fechaFin == null || medicamentosIndicados.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            codigoConsulta = Integer.parseInt(txtCodigoConsulta.getText().trim());
            if (codigoConsulta < 0) {
                mostrarAlerta("El código de la consulta debe ser un número positivo");
                return;
            }

            Tratamientos tratamiento = new Tratamientos();
            tratamiento.setDescripcion(descripcion);
            tratamiento.setFechaInicio(fechaInicio);
            tratamiento.setFechaFin(fechaFin);
            tratamiento.setMedicamentosIndicados(medicamentosIndicados);
            tratamiento.setCodigoConsulta(codigoConsulta);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_AgregarTratamientos(?, ?, ?, ?, ?)}");
            stmt.setString(1, tratamiento.getDescripcion());
            stmt.setObject(2, tratamiento.getFechaInicio());
            stmt.setObject(3, tratamiento.getFechaFin());
            stmt.setString(4, tratamiento.getMedicamentosIndicados());
            stmt.setInt(5, tratamiento.getCodigoConsulta());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("El código de la consulta debe ser un número entero");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a ingresar");
        }
    }

    @FXML
    public void buttonEditarTratamiento(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoTratamiento.getText().trim());
            String descripcion = txtDescripcion.getText().trim();
            LocalDate fechaInicio = dateTimePickerInicio.getValue();
            LocalDate fechaFin = dateTimePickerFin.getValue();
            String medicamentosIndicados = txtMedicamentosIndicados.getText().trim();
            int codigoConsulta = Integer.parseInt(txtCodigoConsulta.getText().trim());

            if (fechaInicio == null || descripcion.isEmpty() || fechaFin == null || medicamentosIndicados.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (codigo < 0 || codigoConsulta < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Tratamientos tratamiento = new Tratamientos();
            tratamiento.setCodigoTratamiento(codigo);
            tratamiento.setDescripcion(descripcion);
            tratamiento.setFechaInicio(fechaInicio);
            tratamiento.setFechaFin(fechaFin);
            tratamiento.setMedicamentosIndicados(medicamentosIndicados);
            tratamiento.setCodigoConsulta(codigoConsulta);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarTratamientos(?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, tratamiento.getCodigoTratamiento());
            stmt.setString(2, tratamiento.getDescripcion());
            stmt.setObject(3, tratamiento.getFechaInicio());
            stmt.setObject(4, tratamiento.getFechaFin());
            stmt.setString(5, tratamiento.getMedicamentosIndicados());
            stmt.setInt(6, tratamiento.getCodigoConsulta());
            stmt.execute();
            System.out.println("Tratamiento actualizado correctamente.");
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarTratamiento(ActionEvent event) {
        Tratamientos tratamientoSeleccionado = tblTratamiento.getSelectionModel().getSelectedItem();

        if (tratamientoSeleccionado != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarTratamientos(?)}");
                stmt.setInt(1, tratamientoSeleccionado.getCodigoTratamiento());
                stmt.execute();

                System.out.println("Tratamiento eliminado correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione un tratamiento de la tabla para eliminar.");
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
