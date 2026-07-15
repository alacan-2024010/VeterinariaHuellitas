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
import org.alanlacan.models.Vacunas;

public class VacunaController implements Initializable{
    
    @FXML private Button btnRegresar;

    private ObservableList<Vacunas> listaVacunas;

    @FXML private TableColumn<Vacunas, Integer> colCodigoVacuna;
    @FXML private TableColumn<Vacunas, String> colNombreVacuna;
    @FXML private TableColumn<Vacunas, String> colDescripcion;
    @FXML private TableColumn<Vacunas, String> colDosis;
    @FXML private TableColumn<Vacunas, Integer> colFrecuenciaMes;
    @FXML private TableView<Vacunas> tblVacuna;

    @FXML private TextField txtCodigoVacuna;
    @FXML private TextField txtNombreVacuna;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtDosis;
    @FXML private TextField txtFrecuenciaMes;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblVacuna.setItems(getVacunas());

        colCodigoVacuna.setCellValueFactory(new PropertyValueFactory<>("codigoVacuna"));
        colNombreVacuna.setCellValueFactory(new PropertyValueFactory<>("nombreVacuna"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colDosis.setCellValueFactory(new PropertyValueFactory<>("dosis"));
        colFrecuenciaMes.setCellValueFactory(new PropertyValueFactory<>("frecuenciaMes"));
    }

    public void mostrarDatos() {
        listaVacunas = FXCollections.observableArrayList();

        tblVacuna.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoVacuna.setText(String.valueOf(newSelection.getCodigoVacuna()));
                txtNombreVacuna.setText(newSelection.getNombreVacuna());
                txtDescripcion.setText(newSelection.getDescripcion());
                txtDosis.setText(newSelection.getDosis());
                txtFrecuenciaMes.setText(String.valueOf(newSelection.getFrecuenciaMes()));
            } else {
                txtCodigoVacuna.clear();
                txtNombreVacuna.clear();
                txtDescripcion.clear();
                txtDosis.clear();
                txtFrecuenciaMes.clear();
            }
        });
    }

    public ObservableList<Vacunas> getVacunas() {
        ObservableList<Vacunas> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_ListarVacunas()}");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Vacunas(
                    rs.getInt("codigoVacuna"),
                    rs.getString("nombreVacuna"),
                    rs.getString("descripcion"),
                    rs.getString("dosis"),
                    rs.getInt("frecuenciaMes")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public ObservableList<Vacunas> buscarVacunaPorCodigo(int codigo) {
        ObservableList<Vacunas> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_BuscarVacunas(?)}");
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Vacunas(
                    rs.getInt("codigoVacuna"),
                    rs.getString("nombreVacuna"),
                    rs.getString("descripcion"),
                    rs.getString("dosis"),
                    rs.getInt("frecuenciaMes")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoVacuna.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoVacuna.getText());
                tblVacuna.setItems(buscarVacunaPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("Código inválido.");
            }
        } else {
            cargarDatos();
        }
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoVacuna.clear();
        txtNombreVacuna.clear();
        txtDescripcion.clear();
        txtDosis.clear();
        txtFrecuenciaMes.clear();
        tblVacuna.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    public void buttonAgregarVacuna(ActionEvent event) {
        String nombre = txtNombreVacuna.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String dosis = txtDosis.getText().trim();
        int frecuencia;

        if (nombre.isEmpty() || descripcion.isEmpty() || dosis.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            frecuencia = Integer.parseInt(txtFrecuenciaMes.getText().trim());
            if (frecuencia <= 0) {
                mostrarAlerta("La frecuencia debe ser mayor a 0");
                return;
            }

            Vacunas vacuna = new Vacunas();
            vacuna.setNombreVacuna(nombre);
            vacuna.setDescripcion(descripcion);
            vacuna.setDosis(dosis);
            vacuna.setFrecuenciaMes(frecuencia);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_AgregarVacunas(?, ?, ?, ?)}");
            stmt.setString(1, vacuna.getNombreVacuna());
            stmt.setString(2, vacuna.getDescripcion());
            stmt.setString(3, vacuna.getDosis());
            stmt.setInt(4, vacuna.getFrecuenciaMes());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("La frecuencia debe ser un número entero mayor a 0");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarVacuna(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoVacuna.getText().trim());
            String nombre = txtNombreVacuna.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            String dosis = txtDosis.getText().trim();
            int frecuencia = Integer.parseInt(txtFrecuenciaMes.getText().trim());

            if (nombre.isEmpty() || descripcion.isEmpty() || dosis.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (codigo < 0) {
                mostrarAlerta("El código de la vacuna debe ser un número positivo");
                return;
            }

            if (frecuencia <= 0) {
                mostrarAlerta("La frecuencia debe ser mayor a 0");
                return;
            }

            Vacunas vacuna = new Vacunas();
            vacuna.setCodigoVacuna(codigo);
            vacuna.setNombreVacuna(nombre);
            vacuna.setDescripcion(descripcion);
            vacuna.setDosis(dosis);
            vacuna.setFrecuenciaMes(frecuencia);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarVacunas(?, ?, ?, ?, ?)}");
            stmt.setInt(1, vacuna.getCodigoVacuna());
            stmt.setString(2, vacuna.getNombreVacuna());
            stmt.setString(3, vacuna.getDescripcion());
            stmt.setString(4, vacuna.getDosis());
            stmt.setInt(5, vacuna.getFrecuenciaMes());
            stmt.execute();
            cargarDatos();
            System.out.println("Vacuna actualizada correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El código de la vacuna debe ser un número entero y la frecuencia debe ser mayor a 0");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarVacuna(ActionEvent event) {
        Vacunas vacunaSeleccionada = tblVacuna.getSelectionModel().getSelectedItem();

        if (vacunaSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarVacunas(?)}");
                stmt.setInt(1, vacunaSeleccionada.getCodigoVacuna());
                stmt.execute();
                System.out.println("Vacuna eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione una vacuna de la tabla para eliminar.");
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
