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
import org.alanlacan.models.Medicamentos;

public class MedicamentoController implements Initializable{
    
    @FXML private Button btnRegresar;

    private ObservableList<Medicamentos> listaMedicamentos;

    @FXML private TableColumn<Medicamentos, Integer> colCodigoMedicamento;
    @FXML private TableColumn<Medicamentos, String> colNombreMedicamento;
    @FXML private TableColumn<Medicamentos, String> colDescripcion;
    @FXML private TableColumn<Medicamentos, Integer> colStock;
    @FXML private TableColumn<Medicamentos, Double> colPrecioUnitario;
    @FXML private TableColumn<Medicamentos, LocalDate> colFechaVencimiento;
    @FXML private TableColumn<Medicamentos, Integer> colCodigoProveedor;
    @FXML private TableView<Medicamentos> tblMedicamento;

    @FXML private TextField txtCodigoMedicamento;
    @FXML private TextField txtNombreMedicamento;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtStock;
    @FXML private TextField txtPrecioUnitario;
    @FXML private TextField txtCodigoProveedor;

    @FXML private DatePicker dateTimePicker;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
    }

    public void cargarDatos() {
        tblMedicamento.setItems(getMedicamentos());

        colCodigoMedicamento.setCellValueFactory(new PropertyValueFactory<>("codigoMedicamento"));
        colNombreMedicamento.setCellValueFactory(new PropertyValueFactory<>("nombreMedicamento"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colPrecioUnitario.setCellValueFactory(new PropertyValueFactory<>("precioUnitario"));
        colFechaVencimiento.setCellValueFactory(new PropertyValueFactory<>("fechaVencimiento"));
        colCodigoProveedor.setCellValueFactory(new PropertyValueFactory<>("codigoProveedor"));
    }

    public void mostrarDatos() {
        listaMedicamentos = FXCollections.observableArrayList();

        tblMedicamento.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoMedicamento.setText(String.valueOf(newSelection.getCodigoMedicamento()));
                txtNombreMedicamento.setText(newSelection.getNombreMedicamento());
                txtDescripcion.setText(newSelection.getDescripcion());
                txtStock.setText(String.valueOf(newSelection.getStock()));
                txtPrecioUnitario.setText(String.valueOf(newSelection.getPrecioUnitario()));
                dateTimePicker.setValue(newSelection.getFechaVencimiento());
                txtCodigoProveedor.setText(String.valueOf(newSelection.getCodigoProveedor()));
            } else {
                txtCodigoMedicamento.clear();
                txtNombreMedicamento.clear();
                txtDescripcion.clear();
                txtStock.clear();
                txtPrecioUnitario.clear();
                dateTimePicker.setValue(null);
                txtCodigoProveedor.clear();
            }
        });
    }

    public ObservableList<Medicamentos> buscarMedicamentoPorCodigo(int codigo) {
        ObservableList<Medicamentos> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_BuscarMedicamentos(?)}");
            cs.setInt(1, codigo);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Medicamentos(
                    rs.getInt("codigoMedicamento"),
                    rs.getString("nombreMedicamento"),
                    rs.getString("descripcion"),
                    rs.getInt("stock"),
                    rs.getDouble("precioUnitario"),
                    rs.getDate("fechaVencimiento").toLocalDate(),
                    rs.getInt("codigoProveedor")
                ));
            }
        } catch (Exception e) {
            System.err.println("Error al buscar Medicamento: " + e.getMessage());
        }
        return lista;
    }

    public ObservableList<Medicamentos> getMedicamentos() {
        ObservableList<Medicamentos> lista = FXCollections.observableArrayList();
        try {
            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_ListarMedicamentos()}");
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                lista.add(new Medicamentos(
                    rs.getInt("codigoMedicamento"),
                    rs.getString("nombreMedicamento"),
                    rs.getString("descripcion"),
                    rs.getInt("stock"),
                    rs.getDouble("precioUnitario"),
                    rs.getDate("fechaVencimiento").toLocalDate(),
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
        txtCodigoMedicamento.clear();
        txtNombreMedicamento.clear();
        txtDescripcion.clear();
        txtStock.clear();
        txtPrecioUnitario.clear();
        dateTimePicker.setValue(null);
        txtCodigoProveedor.clear();
        tblMedicamento.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoMedicamento.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoMedicamento.getText());
                tblMedicamento.setItems(buscarMedicamentoPorCodigo(codigo));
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
    public void buttonAgregarMedicamento(ActionEvent event) {
        String nombre = txtNombreMedicamento.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        int stock;
        Double precioUnitario;
        LocalDate fecha = dateTimePicker.getValue();
        int codigoProveedor;

        if (fecha == null || descripcion.isEmpty() || nombre.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            stock = Integer.parseInt(txtStock.getText().trim());
            if (stock < 0) {
                mostrarAlerta("El stock debe ser mayor a 0");
                return;
            }

            precioUnitario = Double.parseDouble(txtPrecioUnitario.getText().trim());
            if (precioUnitario <= 0.00) {
                mostrarAlerta("El precio debe ser mayor a 0");
                return;
            }

            codigoProveedor = Integer.parseInt(txtCodigoProveedor.getText().trim());
            if (codigoProveedor < 0) {
                mostrarAlerta("El código debe ser un número positivo");
                return;
            }

            Medicamentos medicamento = new Medicamentos();
            medicamento.setNombreMedicamento(nombre);
            medicamento.setDescripcion(descripcion);
            medicamento.setStock(stock);
            medicamento.setPrecioUnitario(precioUnitario);
            medicamento.setFechaVencimiento(fecha);
            medicamento.setCodigoProveedor(codigoProveedor);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_AgregarMedicamentos(?, ?, ?, ?, ?, ?)}");
            cs.setString(1, medicamento.getNombreMedicamento());
            cs.setString(2, medicamento.getDescripcion());
            cs.setInt(3, medicamento.getStock());
            cs.setDouble(4, medicamento.getPrecioUnitario());
            cs.setObject(5, medicamento.getFechaVencimiento());
            cs.setInt(6, medicamento.getCodigoProveedor());
            cs.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("El stock debe ser mayor a 0, al igual que el precio, y el código del Proveedor debe ser un número entero");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarMedicamento(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoMedicamento.getText().trim());
            String nombre = txtNombreMedicamento.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            int stock = Integer.parseInt(txtStock.getText().trim());
            Double precioUnitario = Double.parseDouble(txtPrecioUnitario.getText().trim());
            LocalDate fecha = dateTimePicker.getValue();
            int codigoProveedor = Integer.parseInt(txtCodigoProveedor.getText().trim());

            if (fecha == null || descripcion.isEmpty() || nombre.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (stock < 0) {
                mostrarAlerta("El stock debe ser mayor a 0");
                return;
            }

            if (precioUnitario <= 0.00) {
                mostrarAlerta("El precio debe ser mayor a 0");
                return;
            }

            if (codigo < 0 || codigoProveedor < 0) {
                mostrarAlerta("Los códigos deben ser números positivos");
                return;
            }

            Medicamentos medicamento = new Medicamentos();
            medicamento.setCodigoMedicamento(codigo);
            medicamento.setNombreMedicamento(nombre);
            medicamento.setDescripcion(descripcion);
            medicamento.setStock(stock);
            medicamento.setPrecioUnitario(precioUnitario);
            medicamento.setFechaVencimiento(fecha);
            medicamento.setCodigoProveedor(codigoProveedor);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement cs = conexion.prepareCall("{CALL sp_EditarMedicamentos(?, ?, ?, ?, ?, ?, ?)}");
            cs.setInt(1, medicamento.getCodigoMedicamento());
            cs.setString(2, medicamento.getNombreMedicamento());
            cs.setString(3, medicamento.getDescripcion());
            cs.setInt(4, medicamento.getStock());
            cs.setDouble(5, medicamento.getPrecioUnitario());
            cs.setObject(6, medicamento.getFechaVencimiento());
            cs.setInt(7, medicamento.getCodigoProveedor());
            cs.execute();
            cargarDatos();
            System.out.println("Medicamento actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El stock debe ser mayor a 0, al igual que el precio, y el código del Proveedor debe ser un número entero");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarMedicamento(ActionEvent event) {
        Medicamentos medicamentoSeleccionado = tblMedicamento.getSelectionModel().getSelectedItem();

        if (medicamentoSeleccionado != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarMedicamentos(?)}");
                stmt.setInt(1, medicamentoSeleccionado.getCodigoMedicamento());
                stmt.execute();

                System.out.println("Medicamento eliminado correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Por favor, seleccione un Medicamento de la tabla para eliminar.");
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
