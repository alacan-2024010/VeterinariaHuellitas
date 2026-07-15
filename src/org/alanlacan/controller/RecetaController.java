package org.alanlacan.controller;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.alanlacan.db.Conexion;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import javafx.scene.control.Alert;
import javax.swing.JOptionPane;
import org.alanlacan.models.Recetas;
import org.alanlacan.report.GenerarReporte;

public class RecetaController implements Initializable{
   
    @FXML private Button btnRegresar;
    @FXML private Button btnReporte;

    private ObservableList<Recetas> listaRecetas;

    @FXML private TableColumn<Recetas, Integer> colCodigoReceta;
    @FXML private TableColumn<Recetas, String> colDosis;
    @FXML private TableColumn<Recetas, String> colFrecuencia;
    @FXML private TableColumn<Recetas, Integer> colDuracionDia;
    @FXML private TableColumn<Recetas, String> colIndicaciones;
    @FXML private TableColumn<Recetas, Integer> colCodigoConsulta;
    @FXML private TableColumn<Recetas, Integer> colCodigoMedicamento;
    @FXML private TableView<Recetas> tblReceta;

    @FXML private TextField txtCodigoReceta;
    @FXML private TextField txtDosis;
    @FXML private TextField txtFrecuencia;
    @FXML private TextField txtDuracionDia;
    @FXML private TextField txtIndicaciones;
    @FXML private TextField txtCodigoConsulta;
    @FXML private TextField txtCodigoMedicamento;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblReceta.setItems(getRecetas());

        colCodigoReceta.setCellValueFactory(new PropertyValueFactory<>("codigoReceta"));
        colDosis.setCellValueFactory(new PropertyValueFactory<>("dosis"));
        colFrecuencia.setCellValueFactory(new PropertyValueFactory<>("frecuencia"));
        colDuracionDia.setCellValueFactory(new PropertyValueFactory<>("duracionDia"));
        colIndicaciones.setCellValueFactory(new PropertyValueFactory<>("indicaciones"));
        colCodigoConsulta.setCellValueFactory(new PropertyValueFactory<>("codigoConsulta"));
        colCodigoMedicamento.setCellValueFactory(new PropertyValueFactory<>("codigoMedicamento"));
    }

    public void mostrarDatos() {
        listaRecetas = FXCollections.observableArrayList();

        tblReceta.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoReceta.setText(String.valueOf(newSelection.getCodigoReceta()));
                txtDosis.setText(newSelection.getDosis());
                txtFrecuencia.setText(newSelection.getFrecuencia());
                txtDuracionDia.setText(String.valueOf(newSelection.getDuracionDia()));
                txtIndicaciones.setText(newSelection.getIndicaciones());
                txtCodigoConsulta.setText(String.valueOf(newSelection.getCodigoConsulta()));
                txtCodigoMedicamento.setText(String.valueOf(newSelection.getCodigoMedicamento()));
            } else {
                txtCodigoReceta.clear();
                txtDosis.clear();
                txtFrecuencia.clear();
                txtDuracionDia.clear();
                txtIndicaciones.clear();
                txtCodigoConsulta.clear();
                txtCodigoMedicamento.clear();
            }
        });
    }

    public ObservableList<Recetas> buscarRecetaPorCodigo(int codigo) {
        ObservableList<Recetas> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_BuscarRecetas(?)}");
            cs.setInt(1, codigo);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Recetas(
                    rs.getInt("codigoReceta"),
                    rs.getString("dosis"),
                    rs.getString("frecuencia"),
                    rs.getInt("duracionDia"),
                    rs.getString("indicaciones"),
                    rs.getInt("codigoConsulta"),
                    rs.getInt("codigoMedicamento")
                ));
            }
        } catch (Exception e) {
            System.err.println("Error al buscar Receta: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Recetas> getRecetas() {
        ObservableList<Recetas> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_ListarRecetas()}");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Recetas(
                    rs.getInt("codigoReceta"),
                    rs.getString("dosis"),
                    rs.getString("frecuencia"),
                    rs.getInt("duracionDia"),
                    rs.getString("indicaciones"),
                    rs.getInt("codigoConsulta"),
                    rs.getInt("codigoMedicamento")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoReceta.clear();
        txtDosis.clear();
        txtFrecuencia.clear();
        txtDuracionDia.clear();
        txtIndicaciones.clear();
        txtCodigoConsulta.clear();
        txtCodigoMedicamento.clear();
        tblReceta.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoReceta.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoReceta.getText());
                tblReceta.setItems(buscarRecetaPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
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
    public void buttonAgregarReceta(ActionEvent event) {
        String dosis = txtDosis.getText().trim();
        String frecuencia = txtFrecuencia.getText().trim();
        String indicaciones = txtIndicaciones.getText().trim();
        int duracionDia;
        int codigoConsulta;
        int codigoMedicamento;

        if (dosis.isEmpty() || frecuencia.isEmpty() || indicaciones.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            duracionDia = Integer.parseInt(txtDuracionDia.getText().trim());
            if (duracionDia <= 0) {
                mostrarAlerta("La duración debe ser un número mayor a 0");
                return;
            }

            codigoConsulta = Integer.parseInt(txtCodigoConsulta.getText().trim());
            codigoMedicamento = Integer.parseInt(txtCodigoMedicamento.getText().trim());

            if (codigoConsulta <= 0 || codigoMedicamento <= 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Recetas receta = new Recetas();
            receta.setDosis(dosis);
            receta.setFrecuencia(frecuencia);
            receta.setDuracionDia(duracionDia);
            receta.setIndicaciones(indicaciones);
            receta.setCodigoConsulta(codigoConsulta);
            receta.setCodigoMedicamento(codigoMedicamento);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_AgregarRecetas(?, ?, ?, ?, ?, ?)}");
            stmt.setString(1, receta.getDosis());
            stmt.setString(2, receta.getFrecuencia());
            stmt.setInt(3, receta.getDuracionDia());
            stmt.setString(4, receta.getIndicaciones());
            stmt.setInt(5, receta.getCodigoConsulta());
            stmt.setInt(6, receta.getCodigoMedicamento());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("La duración de días debe ser un número entero, al igual que los códigos");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a ingresar");
        }
    }

    @FXML
    public void buttonEditarReceta(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoReceta.getText().trim());
            String dosis = txtDosis.getText().trim();
            String frecuencia = txtFrecuencia.getText().trim();
            int duracionDia = Integer.parseInt(txtDuracionDia.getText().trim());
            String indicaciones = txtIndicaciones.getText().trim();
            int codigoConsulta = Integer.parseInt(txtCodigoConsulta.getText().trim());
            int codigoMedicamento = Integer.parseInt(txtCodigoMedicamento.getText().trim());

            if (dosis.isEmpty() || frecuencia.isEmpty() || indicaciones.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (duracionDia <= 0) {
                mostrarAlerta("La duración debe ser un número mayor a 0");
                return;
            }

            if (codigoConsulta <= 0 || codigoMedicamento <= 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Recetas receta = new Recetas();
            receta.setCodigoReceta(codigo);
            receta.setDosis(dosis);
            receta.setFrecuencia(frecuencia);
            receta.setDuracionDia(duracionDia);
            receta.setIndicaciones(indicaciones);
            receta.setCodigoConsulta(codigoConsulta);
            receta.setCodigoMedicamento(codigoMedicamento);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarRecetas(?, ?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, receta.getCodigoReceta());
            stmt.setString(2, receta.getDosis());
            stmt.setString(3, receta.getFrecuencia());
            stmt.setInt(4, receta.getDuracionDia());
            stmt.setString(5, receta.getIndicaciones());
            stmt.setInt(6, receta.getCodigoConsulta());
            stmt.setInt(7, receta.getCodigoMedicamento());
            stmt.execute();
            System.out.println("Receta actualizada correctamente.");
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("La duración de días debe ser un número entero, al igual que los códigos");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a ingresar");
        }
    }

    @FXML
    public void buttonEliminarReceta(ActionEvent event) {
        Recetas recetaSeleccionada = tblReceta.getSelectionModel().getSelectedItem();

        if (recetaSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarRecetas(?)}");
                stmt.setInt(1, recetaSeleccionada.getCodigoReceta());
                stmt.execute();

                System.out.println("Receta eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione una Receta de la tabla para eliminar.");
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
        GenerarReporte.mostrarReporte("ReporteUnoImprimir.jasper", "Reporte de Recetas", parametros);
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
