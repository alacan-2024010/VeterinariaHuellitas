package org.alanlacan.controller;
import java.io.IOException;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
import org.alanlacan.models.Compras;

public class CompraController implements Initializable{
    
    @FXML private Button btnRegresar;

    private ObservableList<Compras> listaCompras;

    @FXML private TableColumn<Compras, Integer> colCodigoCompra;
    @FXML private TableColumn<Compras, LocalDate> colFechaCompra;
    @FXML private TableColumn<Compras, Double> colTotal;
    @FXML private TableColumn<Compras, String> colDetalle;
    @FXML private TableColumn<Compras, Integer> colCodigoProveedor;
    @FXML private TableView<Compras> tblCompra;

    @FXML private TextField txtCodigoCompra;
    @FXML private TextField txtTotal;
    @FXML private TextField txtDetalle;
    @FXML private TextField txtCodigoProveedor;

    @FXML private DatePicker dateTimePicker;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblCompra.setItems(getCompras());

        colCodigoCompra.setCellValueFactory(new PropertyValueFactory<>("codigoCompra"));
        colFechaCompra.setCellValueFactory(new PropertyValueFactory<>("fechaCompra"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
        colCodigoProveedor.setCellValueFactory(new PropertyValueFactory<>("codigoProveedor"));
    }

    public void mostrarDatos() {
        listaCompras = FXCollections.observableArrayList();
        tblCompra.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoCompra.setText(String.valueOf(newSelection.getCodigoCompra()));
                dateTimePicker.setValue(newSelection.getFechaCompra());
                txtTotal.setText(String.valueOf(newSelection.getTotal()));
                txtDetalle.setText(newSelection.getDetalle());
                txtCodigoProveedor.setText(String.valueOf(newSelection.getCodigoProveedor()));
            } else {
                txtCodigoCompra.clear();
                dateTimePicker.setValue(null);
                txtTotal.clear();
                txtDetalle.clear();
                txtCodigoProveedor.clear();
            }
        });
    }

    public ObservableList<Compras> buscarCompraPorCodigo(int codigo) {
        ObservableList<Compras> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_BuscarCompras(?)}");
            cs.setInt(1, codigo);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Compras(
                    rs.getInt("codigoCompra"),
                    rs.getDate("fechaCompra").toLocalDate(),
                    rs.getDouble("total"),
                    rs.getString("detalle"),
                    rs.getInt("codigoProveedor")
                ));
            }
        } catch (Exception e) {
            System.err.println("Error al buscar compra: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Compras> getCompras() {
        ObservableList<Compras> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_ListarCompras()}");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Compras(
                    rs.getInt("codigoCompra"),
                    rs.getDate("fechaCompra").toLocalDate(),
                    rs.getDouble("total"),
                    rs.getString("detalle"),
                    rs.getInt("codigoProveedor")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoCompra.clear();
        dateTimePicker.setValue(null);
        txtTotal.clear();
        txtDetalle.clear();
        txtCodigoProveedor.clear();
        tblCompra.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoCompra.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoCompra.getText());
                tblCompra.setItems(buscarCompraPorCodigo(codigo));
            } catch (NumberFormatException e) {
                System.err.println("El código debe ser un número entero.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Por favor, ingrese un código de compra para buscar.");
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
    public void buttonAgregarCompra(ActionEvent event) {
        LocalDate fecha = dateTimePicker.getValue();
        Double total;
        String detalle = txtDetalle.getText().trim();
        int codigoProveedor;

        if (fecha == null || detalle.isEmpty() || txtTotal.getText().isEmpty() || txtCodigoProveedor.getText().isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            total = Double.parseDouble(txtTotal.getText().trim());
            if (total <= 0.00) {
                mostrarAlerta("El total debe ser mayor a 0");
                return;
            }

            codigoProveedor = Integer.parseInt(txtCodigoProveedor.getText().trim());
            if (codigoProveedor < 0) {
                mostrarAlerta("El código debe ser un número positivo");
                return;
            }

            Compras compras = new Compras();
            compras.setFechaCompra(fecha);
            compras.setTotal(total);
            compras.setDetalle(detalle);
            compras.setCodigoProveedor(codigoProveedor);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{call sp_AgregarCompras(?, ?, ?, ?)}");
            cs.setObject(1, compras.getFechaCompra());
            cs.setDouble(2, compras.getTotal());
            cs.setString(3, compras.getDetalle());
            cs.setInt(4, compras.getCodigoProveedor());
            cs.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("El código debe ser un número entero y el total debe ser un número válido");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarCompra(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoCompra.getText().trim());
            LocalDate fecha = dateTimePicker.getValue();
            Double total = Double.parseDouble(txtTotal.getText().trim());
            String detalle = txtDetalle.getText().trim();
            int codigoProveedor = Integer.parseInt(txtCodigoProveedor.getText().trim());

            if (fecha == null || detalle.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (total <= 0.00) {
                mostrarAlerta("El total debe ser mayor a 0");
                return;
            }

            if (codigoProveedor < 0) {
                mostrarAlerta("El código debe ser un número positivo");
                return;
            }

            Compras compras = new Compras();
            compras.setCodigoCompra(codigo);
            compras.setFechaCompra(fecha);
            compras.setTotal(total);
            compras.setDetalle(detalle);
            compras.setCodigoProveedor(codigoProveedor);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{call sp_EditarCompras(?, ?, ?, ?, ?)}");
            cs.setInt(1, compras.getCodigoCompra());
            cs.setObject(2, compras.getFechaCompra());
            cs.setDouble(3, compras.getTotal());
            cs.setString(4, compras.getDetalle());
            cs.setInt(5, compras.getCodigoProveedor());

            cs.execute();
            cargarDatos();
            System.out.println("Compra actualizada correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El código debe ser un número entero y el total debe ser un número válido");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarCompra(ActionEvent event) {
        Compras compraSeleccionada = tblCompra.getSelectionModel().getSelectedItem();

        if (compraSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{call sp_EliminarCompras(?)}");
                stmt.setInt(1, compraSeleccionada.getCodigoCompra());
                stmt.execute();

                System.out.println("Compra eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione una compra de la tabla para eliminar.");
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
