package org.alanlacan.controller;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import org.alanlacan.db.Conexion;
import org.alanlacan.models.Facturas;
import org.alanlacan.report.GenerarReporte;


public class FacturaController implements Initializable{
    
    @FXML private Button btnRegresar;
    @FXML private Button btnReporte;

    private ObservableList<Facturas> listaFacturas;

    @FXML private TableColumn<Facturas, Integer> colCodigoFactura;
    @FXML private TableColumn<Facturas, LocalDate> colFechaEmision;
    @FXML private TableColumn<Facturas, Double> colTotal;
    @FXML private TableColumn<Facturas, String> colMetodoPago;
    @FXML private TableColumn<Facturas, Integer> colCodigoCliente;
    @FXML private TableColumn<Facturas, Integer> colCodigoEmpleado;
    @FXML private TableView<Facturas> tblFactura;

    @FXML private TextField txtCodigoFactura;
    @FXML private TextField txtTotal;
    @FXML private TextField txtCodigoCliente;
    @FXML private TextField txtCodigoEmpleado;

    @FXML private DatePicker dateTimePicker;
    @FXML private ComboBox<String> cmbMetodoPago;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
        cmbMetodoPago.getItems().addAll("Efectivo", "Transferencia", "Tarjeta");
    }

    public void cargarDatos() {
        tblFactura.setItems(getFacturas());

        colCodigoFactura.setCellValueFactory(new PropertyValueFactory<>("codigoFactura"));
        colFechaEmision.setCellValueFactory(new PropertyValueFactory<>("fechaEmision"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colMetodoPago.setCellValueFactory(new PropertyValueFactory<>("metodoPago"));
        colCodigoCliente.setCellValueFactory(new PropertyValueFactory<>("codigoCliente"));
        colCodigoEmpleado.setCellValueFactory(new PropertyValueFactory<>("codigoEmpleado"));
    }

    public void mostrarDatos() {
        listaFacturas = FXCollections.observableArrayList();

        tblFactura.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoFactura.setText(String.valueOf(newSelection.getCodigoFactura()));
                dateTimePicker.setValue(newSelection.getFechaEmision());
                txtTotal.setText(String.valueOf(newSelection.getTotal()));
                cmbMetodoPago.setValue(newSelection.getMetodoPago());
                txtCodigoCliente.setText(String.valueOf(newSelection.getCodigoCliente()));
                txtCodigoEmpleado.setText(String.valueOf(newSelection.getCodigoEmpleado()));
            } else {
                txtCodigoFactura.clear();
                dateTimePicker.setValue(null);
                txtTotal.clear();
                cmbMetodoPago.setValue(null);
                txtCodigoCliente.clear();
                txtCodigoEmpleado.clear();
            }
        });
    }

    public ObservableList<Facturas> buscarFacturaPorCodigo(int codigo) {
        ObservableList<Facturas> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_BuscarFacturas(?)}");
            cs.setInt(1, codigo);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Facturas(
                    rs.getInt("codigoFactura"),
                    rs.getDate("fechaEmision").toLocalDate(),
                    rs.getDouble("total"),
                    rs.getString("metodoPago"),
                    rs.getInt("codigoCliente"),
                    rs.getInt("codigoEmpleado")
                ));
            }
        } catch (Exception e) {
            System.err.println("Error al buscar factura: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Facturas> getFacturas() {
        ObservableList<Facturas> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_ListarFacturas()}");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Facturas(
                    rs.getInt("codigoFactura"),
                    rs.getDate("fechaEmision").toLocalDate(),
                    rs.getDouble("total"),
                    rs.getString("metodoPago"),
                    rs.getInt("codigoCliente"),
                    rs.getInt("codigoEmpleado")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoFactura.clear();
        dateTimePicker.setValue(null);
        txtTotal.clear();
        cmbMetodoPago.setValue(null);
        txtCodigoCliente.clear();
        txtCodigoEmpleado.clear();
        tblFactura.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoFactura.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoFactura.getText());
                tblFactura.setItems(buscarFacturaPorCodigo(codigo));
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
    public void buttonAgregarFactura(ActionEvent event) {
        LocalDate fecha = dateTimePicker.getValue();
        String pago = cmbMetodoPago.getValue();
        Double total;
        int codigoCliente, codigoEmpleado;

        if (fecha == null || pago == null || txtTotal.getText().isEmpty() || txtCodigoCliente.getText().isEmpty() || txtCodigoEmpleado.getText().isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            total = Double.parseDouble(txtTotal.getText().trim());
            if (total <= 0.00) {
                mostrarAlerta("El total debe ser mayor a 0");
                return;
            }

            codigoCliente = Integer.parseInt(txtCodigoCliente.getText().trim());
            codigoEmpleado = Integer.parseInt(txtCodigoEmpleado.getText().trim());

            if (codigoCliente < 0 || codigoEmpleado < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Facturas factura = new Facturas();
            factura.setFechaEmision(fecha);
            factura.setMetodoPago(pago);
            factura.setTotal(total);
            factura.setCodigoCliente(codigoCliente);
            factura.setCodigoEmpleado(codigoEmpleado);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_AgregarFacturas(?, ?, ?, ?, ?)}");
            stmt.setObject(1, factura.getFechaEmision());
            stmt.setDouble(2, factura.getTotal());
            stmt.setString(3, factura.getMetodoPago());
            stmt.setInt(4, factura.getCodigoCliente());
            stmt.setInt(5, factura.getCodigoEmpleado());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros y el total debe ser un número válido");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarFactura(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoFactura.getText().trim());
            LocalDate fecha = dateTimePicker.getValue();
            String pago = cmbMetodoPago.getValue();
            Double total = Double.parseDouble(txtTotal.getText().trim());
            int codigoCliente = Integer.parseInt(txtCodigoCliente.getText().trim());
            int codigoEmpleado = Integer.parseInt(txtCodigoEmpleado.getText().trim());

            if (fecha == null || pago == null) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (total <= 0.00) {
                mostrarAlerta("El total debe ser mayor a 0");
                return;
            }

            if (codigo < 0 || codigoCliente < 0 || codigoEmpleado < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Facturas factura = new Facturas();
            factura.setCodigoFactura(codigo);
            factura.setFechaEmision(fecha);
            factura.setMetodoPago(pago);
            factura.setTotal(total);
            factura.setCodigoCliente(codigoCliente);
            factura.setCodigoEmpleado(codigoEmpleado);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarFacturas(?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, factura.getCodigoFactura());
            stmt.setObject(2, factura.getFechaEmision());
            stmt.setDouble(3, factura.getTotal());
            stmt.setString(4, factura.getMetodoPago());
            stmt.setInt(5, factura.getCodigoCliente());
            stmt.setInt(6, factura.getCodigoEmpleado());
            stmt.execute();
            cargarDatos();
            System.out.println("Factura actualizada correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("Los códigos deben ser números enteros y el total debe ser un número válido");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarFactura(ActionEvent event) {
        Facturas facturaSeleccionada = tblFactura.getSelectionModel().getSelectedItem();

        if (facturaSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarFacturas(?)}");
                stmt.setInt(1, facturaSeleccionada.getCodigoFactura());
                stmt.execute();

                System.out.println("Factura eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione una factura de la tabla para eliminar.");
        }
    }

    @FXML
    public void generarReporte() {
        JOptionPane.showMessageDialog(null, "Su Reporte está listo");
        imprimirReporte();
    }

    @FXML
    public void imprimirReporte() {
        Facturas facturaSeleccionada = tblFactura.getSelectionModel().getSelectedItem();

        if (facturaSeleccionada == null) {
            mostrarAlerta("Selecciona una factura para imprimir");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("codigoF", facturaSeleccionada.getCodigoFactura());

        String reporteRuta = getClass().getResource("/org/alanlacan/report/").getPath() + "/";
        parametros.put("SUBREPORT_DIR", reporteRuta);

        GenerarReporte.mostrarReporte("/org/alanlacan/report/Factura.jasper", "Reporte de Facturas", parametros);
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
