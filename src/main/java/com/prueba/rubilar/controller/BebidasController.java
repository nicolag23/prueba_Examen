package com.prueba.rubilar.controller;

import com.prueba.rubilar.dao.BebidasDaoException;
import com.prueba.rubilar.model.Bebida;
import com.prueba.rubilar.model.Cafe;
import com.prueba.rubilar.model.Te;
import com.prueba.rubilar.repository.BebidasRepository;
import com.prueba.rubilar.repository.BebidasRepositoryImpl;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import java.util.Optional;

public class BebidasController {
    private Bebida bebidaSeleccionada = null;
    private final BebidasRepository repo;

    public BebidasController() {
        this.repo = new BebidasRepositoryImpl();
    }

    @FXML private TextField txtDescripcion;
    @FXML private TextField txtVolumen;
    @FXML private TextField txtPrecio;
    @FXML private CheckBox chkEsFria;
    @FXML private ComboBox<String> cmbCategoria;
    @FXML private ComboBox<String> cmbSubOpcion;
    @FXML private Label lblSubOpcion;
    @FXML private CheckBox chkExtra;
    @FXML private Label lblModo;
    @FXML private Button btnGuardar;
    @FXML public Button btnEliminar;
    @FXML private TextField txtBuscarId;

    @FXML private TableView<Bebida> tableBebidas;
    @FXML private TableColumn<Bebida, Long> colId;
    @FXML private TableColumn<Bebida, String> colDescripcion;
    @FXML private TableColumn<Bebida, String> colTemperatura;
    @FXML private TableColumn<Bebida, Integer> colVolumen;
    @FXML private TableColumn<Bebida, String> colTamano;
    @FXML private TableColumn<Bebida, Double> colPrecio;
    @FXML private TableColumn<Bebida, String> colDetalle;

    @FXML
    public void initialize() {
        configurarFormulario();
        configurarColumnas();
        cargarTabla();

        tableBebidas.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                cargarBebidaEnFormulario(seleccionado);
            }
        });
    }

    private void configurarFormulario() {
        cmbCategoria.setItems(FXCollections.observableArrayList("Café", "Té"));

        cmbCategoria.valueProperty().addListener((obs, anterior, actual) -> {
            if ("Café".equals(actual)) {
                lblSubOpcion.setText("Tipo de café:");
                cmbSubOpcion.setItems(FXCollections.observableArrayList(Cafe.TIPOS_VALIDOS));
                cmbSubOpcion.getSelectionModel().selectFirst();
                cmbSubOpcion.setDisable(false);

                chkExtra.setText("¿Lleva leche?");
                chkExtra.setDisable(false);
            } else if ("Té".equals(actual)) {
                lblSubOpcion.setText("Variedad:");
                cmbSubOpcion.setItems(FXCollections.observableArrayList(Te.VARIEDADES_VALIDAS));
                cmbSubOpcion.getSelectionModel().selectFirst();
                cmbSubOpcion.setDisable(false);

                chkExtra.setText("¿Es orgánico?");
                chkExtra.setDisable(false);
            } else {
                lblSubOpcion.setText("Detalle:");
                cmbSubOpcion.getItems().clear();
                cmbSubOpcion.setDisable(true);
                chkExtra.setText("Opción extra");
                chkExtra.setDisable(true);
            }
        });

        cmbCategoria.getSelectionModel().selectFirst();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colVolumen.setCellValueFactory(new PropertyValueFactory<>("volumenMl"));
        colTamano.setCellValueFactory(new PropertyValueFactory<>("tamano"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        colTemperatura.setCellValueFactory(cellData -> {
            boolean fria = cellData.getValue().isEsFria();
            return new SimpleStringProperty(fria ? "Fría" : "Caliente");
        });

        colDetalle.setCellValueFactory(cellData -> {
            Bebida b = cellData.getValue();
            if (b instanceof Cafe) {
                Cafe c = (Cafe) b;
                return new SimpleStringProperty("Café " + c.getTipoCafe() + (c.isLlevaLeche() ? " (Con leche)" : " (Sin leche)"));
            } else if (b instanceof Te) {
                Te t = (Te) b;
                return new SimpleStringProperty("Té " + t.getVariedad() + (t.isEsOrganico() ? " (Orgánico)" : " (Tradicional)"));
            }
            return new SimpleStringProperty("Otro");
        });
    }

    private void cargarBebidaEnFormulario(Bebida bebida) {
        this.bebidaSeleccionada = bebida;
        txtDescripcion.setText(bebida.getDescripcion());
        txtVolumen.setText(String.valueOf(bebida.getVolumenMl()));
        txtPrecio.setText(String.valueOf(bebida.getPrecio()));
        chkEsFria.setSelected(bebida.isEsFria());

        if (bebida instanceof Cafe) {
            Cafe c = (Cafe) bebida;
            cmbCategoria.setValue("Café");
            cmbSubOpcion.setValue(c.getTipoCafe());
            chkExtra.setSelected(c.isLlevaLeche());
        } else if (bebida instanceof Te) {
            Te t = (Te) bebida;
            cmbCategoria.setValue("Té");
            cmbSubOpcion.setValue(t.getVariedad());
            chkExtra.setSelected(t.isEsOrganico());
        }

        cmbCategoria.setDisable(true);
        lblModo.setText("Modo: Editando ID #" + bebida.getId());
        btnGuardar.setText("Actualizar Bebida");
        btnEliminar.setDisable(false);
    }

    @FXML
    public void guardarBebida() {
        String errores = reglasDeNegocio();
        if (!errores.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación de formulario", errores);
            return;
        }

        try {
            String descripcion = txtDescripcion.getText().trim();
            int volumen = Integer.parseInt(txtVolumen.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            boolean esFria = chkEsFria.isSelected();
            String categoria = cmbCategoria.getValue();
            String subOpcion = cmbSubOpcion.getValue();
            boolean flagExtra = chkExtra.isSelected();

            long id = (bebidaSeleccionada != null) ? bebidaSeleccionada.getId() : 0;

            Bebida bebidaGuardar;
            if ("Café".equals(categoria)) {
                bebidaGuardar = new Cafe(id, esFria, descripcion, volumen, precio, flagExtra, subOpcion);
            } else {
                bebidaGuardar = new Te(id, esFria, descripcion, volumen, precio, flagExtra, subOpcion);
            }

            if (bebidaSeleccionada == null) {
                repo.crearBebida(bebidaGuardar);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Bebida creada correctamente.");
            } else {
                Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
                confirmacion.setTitle("Confirmar actualización");
                confirmacion.setHeaderText("¿Actualizar la bebida ID #" + id + "?");
                confirmacion.setContentText("Se guardarán los cambios en '" + descripcion + "'.");

                Optional<ButtonType> res = confirmacion.showAndWait();
                if (res.isEmpty() || res.get() != ButtonType.OK) {
                    return;
                }

                repo.actualizarBebida(id, bebidaGuardar);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Bebida actualizada correctamente.");
            }

            limpiarFormulario();
            cargarTabla();

        } catch (IllegalArgumentException | BebidasDaoException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", ex.getMessage());
        }
    }

    @FXML
    public void eliminarBebida(ActionEvent actionEvent) {
        if (bebidaSeleccionada == null) return;

        Alert eliminarAlerta = new Alert(Alert.AlertType.CONFIRMATION);
        eliminarAlerta.setTitle("Confirmar eliminación");
        eliminarAlerta.setHeaderText("¿Estás seguro de eliminar '" + bebidaSeleccionada.getDescripcion() + "'?");
        eliminarAlerta.setContentText("Esta acción no se puede deshacer.");

        Optional<ButtonType> resultado = eliminarAlerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                repo.eliminarBebidaPorId(bebidaSeleccionada.getId());
                limpiarFormulario();
                cargarTabla();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado", "Bebida eliminada correctamente.");
            } catch (BebidasDaoException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", ex.getMessage());
            }
        }
    }

    @FXML
    public void buscarPorId() {
        String idTexto = txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            cargarTabla();
            return;
        }
        try {
            long id = Long.parseLong(idTexto);
            Bebida encontrada = repo.obtenerBebidaPorId(id);
            if (encontrada != null) {
                tableBebidas.setItems(FXCollections.observableArrayList(encontrada));
                cargarBebidaEnFormulario(encontrada);
            } else {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sin resultados", "No existe una bebida con ID #" + id);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "ID inválido", "Ingrese un número entero para buscar por ID.");
        } catch (BebidasDaoException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", ex.getMessage());
        }
    }

    @FXML
    public void limpiarFormulario() {
        bebidaSeleccionada = null;
        txtDescripcion.clear();
        txtVolumen.clear();
        txtPrecio.clear();
        txtBuscarId.clear();
        chkEsFria.setSelected(false);
        cmbCategoria.setDisable(false);
        cmbCategoria.getSelectionModel().selectFirst();
        chkExtra.setSelected(false);
        tableBebidas.getSelectionModel().clearSelection();

        lblModo.setText("Modo: Nueva Bebida");
        btnGuardar.setText("Guardar Bebida");
        btnEliminar.setDisable(true);
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            List<Bebida> lista = repo.obtenerBebidas();
            tableBebidas.setItems(FXCollections.observableArrayList(lista));
        } catch (BebidasDaoException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar tabla", ex.getMessage());
        }
    }

    private String reglasDeNegocio() {
        StringBuilder mensaje = new StringBuilder();

        if (txtDescripcion.getText().trim().isEmpty()) {
            mensaje.append("- La descripción no puede estar vacía.\n");
        }

        try {
            int vol = Integer.parseInt(txtVolumen.getText().trim());
            if (vol <= 0) {
                mensaje.append("- El volumen (ml) debe ser mayor a 0.\n");
            }
        } catch (NumberFormatException e) {
            mensaje.append("- El volumen (ml) debe ser un número entero válido.\n");
        }

        try {
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            if (precio <= 0) {
                mensaje.append("- El precio debe ser mayor a 0.\n");
            }
        } catch (NumberFormatException e) {
            mensaje.append("- El precio debe ser un número decimal válido.\n");
        }

        String categoria = cmbCategoria.getValue();
        String subOpcion = cmbSubOpcion.getValue();
        if (categoria == null || subOpcion == null) {
            mensaje.append("- Debe seleccionar categoría y tipo/variedad.\n");
        } else if ("Café".equals(categoria) && !Cafe.TIPOS_VALIDOS.contains(subOpcion)) {
            mensaje.append("- Tipo de café no permitido.\n");
        } else if ("Té".equals(categoria) && !Te.VARIEDADES_VALIDAS.contains(subOpcion)) {
            mensaje.append("- Variedad de té no permitida.\n");
        }

        return mensaje.toString();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}