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
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.alanlacan.db.Conexion;
import org.alanlacan.models.Mascotas;


public class MascotaController implements Initializable{
    
    @FXML private Button btnRegresar;

    private ObservableList<Mascotas> listaMascota;

    @FXML private TableColumn<Mascotas, Integer> colCodigoMascota;
    @FXML private TableColumn<Mascotas, String> colNombreMascota;
    @FXML private TableColumn<Mascotas, String> colEspecie;
    @FXML private TableColumn<Mascotas, String> colRaza;
    @FXML private TableColumn<Mascotas, String> colSexo;
    @FXML private TableColumn<Mascotas, LocalDate> colFechaNacimiento;
    @FXML private TableColumn<Mascotas, String> colColor;
    @FXML private TableColumn<Mascotas, Double> colPesoActualKg;
    @FXML private TableColumn<Mascotas, Integer> colCodigoCliente;
    @FXML private TableView<Mascotas> tblMascota;

    @FXML private TextField txtCodigoMascota;
    @FXML private TextField txtNombreMascota;
    @FXML private TextField txtEspecie;
    @FXML private TextField txtRaza;
    @FXML private TextField txtColor;
    @FXML private TextField txtPesoActualKg;
    @FXML private TextField txtCodigoCliente;

    @FXML private DatePicker dateTimePicker;

    @FXML private ComboBox<String> cmbSexoMascota;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarDatos();
        mostrarDatos();
        cmbSexoMascota.getItems().addAll("Macho", "Hembra");
    }

    public void cargarDatos() {
        tblMascota.setItems(getMascotas());

        colCodigoMascota.setCellValueFactory(new PropertyValueFactory<>("codigoMascota"));
        colNombreMascota.setCellValueFactory(new PropertyValueFactory<>("nombreMascota"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));
        colSexo.setCellValueFactory(new PropertyValueFactory<>("sexo"));
        colFechaNacimiento.setCellValueFactory(new PropertyValueFactory<>("fechaNacimiento"));
        colColor.setCellValueFactory(new PropertyValueFactory<>("color"));
        colPesoActualKg.setCellValueFactory(new PropertyValueFactory<>("pesoActualKg"));
        colCodigoCliente.setCellValueFactory(new PropertyValueFactory<>("codigoCliente"));
    }

    public void mostrarDatos() {
        listaMascota = FXCollections.observableArrayList();

        tblMascota.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigoMascota.setText(String.valueOf(newSelection.getCodigoMascota()));
                txtNombreMascota.setText(newSelection.getNombreMascota());
                txtEspecie.setText(newSelection.getEspecie());
                txtRaza.setText(newSelection.getRaza());
                cmbSexoMascota.setValue(newSelection.getSexo());
                dateTimePicker.setValue(newSelection.getFechaNacimiento());
                txtColor.setText(newSelection.getColor());
                txtPesoActualKg.setText(String.valueOf(newSelection.getPesoActualKg()));
                txtCodigoCliente.setText(String.valueOf(newSelection.getCodigoCliente()));
            } else {
                txtCodigoMascota.clear();
                txtNombreMascota.clear();
                txtEspecie.clear();
                txtRaza.clear();
                cmbSexoMascota.setValue(null);
                dateTimePicker.setValue(null);
                txtColor.clear();
                txtPesoActualKg.clear();
                txtCodigoCliente.clear();
            }
        });
    }

    public ObservableList<Mascotas> buscarMascotaPorCodigo(int codigo) {
        ObservableList<Mascotas> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_BuscarMascotas(?)}");
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Mascotas(
                    rs.getInt("codigoMascota"),
                    rs.getString("nombreMascota"),
                    rs.getString("especie"),
                    rs.getString("raza"),
                    rs.getString("sexo"),
                    rs.getDate("fechaNacimiento").toLocalDate(),
                    rs.getString("color"),
                    rs.getDouble("pesoActualKg"),
                    rs.getInt("codigoCliente")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public ObservableList<Mascotas> getMascotas() {
        ObservableList<Mascotas> lista = FXCollections.observableArrayList();

        try {
            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_ListarMascotas()}");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Mascotas(
                    rs.getInt("codigoMascota"),
                    rs.getString("nombreMascota"),
                    rs.getString("especie"),
                    rs.getString("raza"),
                    rs.getString("sexo"),
                    rs.getDate("fechaNacimiento").toLocalDate(),
                    rs.getString("color"),
                    rs.getDouble("pesoActualKg"),
                    rs.getInt("codigoCliente")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @FXML
    public void buttonLimpiar(ActionEvent event) {
        txtCodigoMascota.clear();
        txtNombreMascota.clear();
        txtEspecie.clear();
        txtRaza.clear();
        cmbSexoMascota.setValue(null);
        dateTimePicker.setValue(null);
        txtColor.clear();
        txtPesoActualKg.clear();
        txtCodigoCliente.clear();
        tblMascota.getSelectionModel().clearSelection();
        cargarDatos();
    }

    @FXML
    public void buttonBuscar(ActionEvent event) {
        if (!txtCodigoMascota.getText().isEmpty()) {
            try {
                int codigo = Integer.parseInt(txtCodigoMascota.getText());
                tblMascota.setItems(buscarMascotaPorCodigo(codigo));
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
    public void buttonAgregarMascota(ActionEvent event) {
        String nombre = txtNombreMascota.getText().trim();
        String especie = txtEspecie.getText().trim();
        String raza = txtRaza.getText().trim();
        String sexo = cmbSexoMascota.getValue();
        LocalDate fecha = dateTimePicker.getValue();
        String color = txtColor.getText().trim();
        Double peso;
        int codigoCliente;

        if (nombre.isEmpty() || especie.isEmpty() || raza.isEmpty() || sexo == null || fecha == null || color.isEmpty()) {
            mostrarAlerta("Todos los campos deben estar llenos");
            return;
        }

        try {
            peso = Double.parseDouble(txtPesoActualKg.getText().trim());
            if (peso <= 0.00) {
                mostrarAlerta("El peso debe ser mayor a 0");
                return;
            }

            codigoCliente = Integer.parseInt(txtCodigoCliente.getText().trim());
            if (codigoCliente < 0) {
                mostrarAlerta("El código de Cliente debe ser positivo");
                return;
            }

            Mascotas mascota = new Mascotas();
            mascota.setNombreMascota(nombre);
            mascota.setEspecie(especie);
            mascota.setRaza(raza);
            mascota.setSexo(sexo);
            mascota.setFechaNacimiento(fecha);
            mascota.setColor(color);
            mascota.setPesoActualKg(peso);
            mascota.setCodigoCliente(codigoCliente);

            Connection conexion = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conexion.prepareCall("{CALL sp_AgregarMascotas(?, ?, ?, ?, ?, ?, ?, ?)}");
            stmt.setString(1, mascota.getNombreMascota());
            stmt.setString(2, mascota.getEspecie());
            stmt.setString(3, mascota.getRaza());
            stmt.setString(4, mascota.getSexo());
            stmt.setObject(5, mascota.getFechaNacimiento());
            stmt.setString(6, mascota.getColor());
            stmt.setDouble(7, mascota.getPesoActualKg());
            stmt.setInt(8, mascota.getCodigoCliente());
            stmt.execute();
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("El peso debe ser mayor a 0 y el código del Cliente debe ser un número entero");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a registrar");
        }
    }

    @FXML
    public void buttonEditarMascota(ActionEvent event) {
        try {
            int codigo = Integer.parseInt(txtCodigoMascota.getText());
            String nombre = txtNombreMascota.getText().trim();
            String especie = txtEspecie.getText().trim();
            String raza = txtRaza.getText().trim();
            String sexo = cmbSexoMascota.getValue();
            LocalDate fecha = dateTimePicker.getValue();
            String color = txtColor.getText().trim();
            Double peso = Double.parseDouble(txtPesoActualKg.getText().trim());
            int codigoCliente = Integer.parseInt(txtCodigoCliente.getText().trim());

            if (nombre.isEmpty() || especie.isEmpty() || raza.isEmpty() || sexo == null || fecha == null || color.isEmpty()) {
                mostrarAlerta("Todos los campos deben estar llenos");
                return;
            }

            if (peso <= 0.00) {
                mostrarAlerta("El peso debe ser mayor a 0");
                return;
            }

            if (codigo < 0 || codigoCliente < 0) {
                mostrarAlerta("Los códigos deben ser positivos");
                return;
            }

            Mascotas mascota = new Mascotas();
            mascota.setCodigoMascota(codigo);
            mascota.setNombreMascota(nombre);
            mascota.setEspecie(especie);
            mascota.setRaza(raza);
            mascota.setSexo(sexo);
            mascota.setFechaNacimiento(fecha);
            mascota.setColor(color);
            mascota.setPesoActualKg(peso);
            mascota.setCodigoCliente(codigoCliente);

            Connection conn = Conexion.getInstancia().getConexion();
            CallableStatement stmt = conn.prepareCall("{CALL sp_EditarMascotas(?, ?, ?, ?, ?, ?, ?, ?, ?)}");
            stmt.setInt(1, mascota.getCodigoMascota());
            stmt.setString(2, mascota.getNombreMascota());
            stmt.setString(3, mascota.getEspecie());
            stmt.setString(4, mascota.getRaza());
            stmt.setString(5, mascota.getSexo());
            stmt.setObject(6, mascota.getFechaNacimiento());
            stmt.setString(7, mascota.getColor());
            stmt.setDouble(8, mascota.getPesoActualKg());
            stmt.setInt(9, mascota.getCodigoCliente());
            stmt.execute();
            System.out.println("Mascota actualizada correctamente.");
            cargarDatos();
        } catch (NumberFormatException e) {
            mostrarAlerta("El peso debe ser mayor a 0 y los códigos deben ser números enteros");
        } catch (Exception e) {
            mostrarAlerta("Verifica los datos a editar");
        }
    }

    @FXML
    public void buttonEliminarMascota(ActionEvent event) {
        Mascotas mascotaSeleccionada = tblMascota.getSelectionModel().getSelectedItem();
        if (mascotaSeleccionada != null) {
            try {
                Connection conn = Conexion.getInstancia().getConexion();
                CallableStatement stmt = conn.prepareCall("{CALL sp_EliminarMascotas(?)}");
                stmt.setInt(1, mascotaSeleccionada.getCodigoMascota());
                stmt.execute();
                System.out.println("Mascota eliminada correctamente.");
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta("Verifica el código a eliminar");
            }
        } else {
            System.out.println("Seleccione una mascota para eliminar.");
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
