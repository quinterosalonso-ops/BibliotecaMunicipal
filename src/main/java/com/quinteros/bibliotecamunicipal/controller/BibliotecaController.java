package com.quinteros.bibliotecamunicipal.controller;

import com.quinteros.bibliotecamunicipal.model.Libro;
import com.quinteros.bibliotecamunicipal.model.Material;
import com.quinteros.bibliotecamunicipal.model.Revista;
import com.quinteros.bibliotecamunicipal.repository.BibliotecaRepository;
import com.quinteros.bibliotecamunicipal.repository.BibliotecaRepositoryException;
import com.quinteros.bibliotecamunicipal.repository.BibliotecaRepositoryImpl;
import javafx.beans.property.ReadOnlyDoubleWrapper;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Optional;

public class BibliotecaController {

    private static final String TIPO_LIBRO = "Libro";
    private static final String TIPO_REVISTA = "Revista";
    private static final List<String> TIPOS_VALIDOS = List.of(TIPO_LIBRO, TIPO_REVISTA);

    @FXML
    private ComboBox<String> cbTipoMaterial;
    @FXML
    private ComboBox<String> cbGenero;
    @FXML
    private ComboBox<String> cbCategoria;
    @FXML
    private TextField txtTitulo;
    @FXML
    private TextField txtAnio;
    @FXML
    private TextField txtCosto;
    @FXML
    private TextField txtBuscarId;
    @FXML
    private CheckBox chkDisponible;
    @FXML
    private CheckBox chkTapaDura;
    @FXML
    private CheckBox chkEsMensual;
    @FXML
    private VBox boxLibro;
    @FXML
    private VBox boxRevista;

    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnActualizar;
    @FXML
    private Button btnEliminar;

    @FXML
    private TableView<Material> tblMateriales;
    @FXML
    private TableColumn<Material, Number> colId;
    @FXML
    private TableColumn<Material, String> colTipo;
    @FXML
    private TableColumn<Material, String> colTitulo;
    @FXML
    private TableColumn<Material, Number> colAnio;
    @FXML
    private TableColumn<Material, Number> colCosto;
    @FXML
    private TableColumn<Material, String> colDisponible;
    @FXML
    private TableColumn<Material, String> colDetalle;

    @FXML
    private Label lblMensaje;

    private final ObservableList<Material> materiales = FXCollections.observableArrayList();
    private BibliotecaRepository repository = new BibliotecaRepositoryImpl();
    private Material seleccionado;

    public void setRepository(BibliotecaRepository repository) {
        this.repository = repository;
        cargarDatos();
    }

    @FXML
    private void initialize() {
        cbTipoMaterial.setItems(FXCollections.observableArrayList(TIPOS_VALIDOS));
        cbTipoMaterial.setValue(TIPO_LIBRO);
        cbGenero.setItems(FXCollections.observableArrayList(Libro.GENEROS_VALIDOS));
        cbCategoria.setItems(FXCollections.observableArrayList(Revista.CATEGORIAS_VALIDAS));

        configurarTabla();

        cbTipoMaterial.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();

        tblMateriales.getSelectionModel().selectedItemProperty().addListener((obs, old, m) -> {
            if (m != null) {
                cargarEnFormulario(m);
            }
        });

        cargarDatos();
    }

    private void configurarTabla() {
        colId.setCellValueFactory(d -> new ReadOnlyObjectWrapper<>(d.getValue().getId()));
        colTitulo.setCellValueFactory(d -> new ReadOnlyStringWrapper(d.getValue().getTitulo()));
        colAnio.setCellValueFactory(d -> new ReadOnlyIntegerWrapper(d.getValue().getAnioPublicacion()));
        colCosto.setCellValueFactory(d -> new ReadOnlyDoubleWrapper(d.getValue().getCostoReposicion()));
        colTipo.setCellValueFactory(d -> new ReadOnlyStringWrapper(
                d.getValue() instanceof Libro ? TIPO_LIBRO : TIPO_REVISTA
        ));
        colDisponible.setCellValueFactory(d -> new ReadOnlyStringWrapper(
                d.getValue().getDisponible() ? "Sí" : "No"
        ));
        colDetalle.setCellValueFactory(d -> {
            if (d.getValue() instanceof Libro) {
                Libro l = (Libro) d.getValue();
                return new ReadOnlyStringWrapper(l.getGenero() + (l.getTieneTapaDura() ? " (Tapa dura)" : ""));
            }
            if (d.getValue() instanceof Revista) {
                Revista r = (Revista) d.getValue();
                return new ReadOnlyStringWrapper(r.getCategoria() + (r.getEsMensual() ? " (Mensual)" : ""));
            }
            return new ReadOnlyStringWrapper("");
        });

        tblMateriales.setItems(materiales);
    }

    private void cargarDatos() {
        try {
            materiales.setAll(repository.obtenerMaterial());
            if (materiales.isEmpty()) {
                registrarLog("No hay materiales registrados en la base de datos.", true);
            } else {
                registrarLog("Datos cargados correctamente (" + materiales.size() + " registros).", false);
            }
        } catch (BibliotecaRepositoryException e) {
            notificarError("Error al cargar datos: " + e.getMessage());
        }
    }

    private void actualizarCamposPorTipo() {
        boolean esLibro = TIPO_LIBRO.equals(cbTipoMaterial.getValue());
        boxLibro.setVisible(esLibro);
        boxLibro.setManaged(esLibro);
        boxRevista.setVisible(!esLibro);
        boxRevista.setManaged(!esLibro);
    }

    private void cargarEnFormulario(Material m) {
        seleccionado = m;
        btnGuardar.setDisable(true);
        btnActualizar.setDisable(false);
        btnEliminar.setDisable(false);

        txtTitulo.setText(m.getTitulo());
        txtAnio.setText(String.valueOf(m.getAnioPublicacion()));
        txtCosto.setText(String.valueOf(m.getCostoReposicion()));
        chkDisponible.setSelected(m.getDisponible());

        if (m instanceof Libro) {
            Libro l = (Libro) m;
            cbTipoMaterial.setValue(TIPO_LIBRO);
            cbGenero.setValue(l.getGenero());
            chkTapaDura.setSelected(l.getTieneTapaDura());
        } else if (m instanceof Revista) {
            Revista r = (Revista) m;
            cbTipoMaterial.setValue(TIPO_REVISTA);
            cbCategoria.setValue(r.getCategoria());
            chkEsMensual.setSelected(r.getEsMensual());
        }
        actualizarCamposPorTipo();
        registrarLog("Material ID " + m.getId() + " cargado en el formulario.", false);
    }

    @FXML
    private void onGuardar() {
        try {
            Material nuevo = validarYConstruirMaterial(null);
            repository.crearMaterial(nuevo);

            limpiarCampos();
            cargarDatos();
            notificarExito("Material registrado correctamente.");
        } catch (IllegalArgumentException | BibliotecaRepositoryException e) {
            notificarError(e.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        if (seleccionado == null) {
            notificarError("Seleccione un material de la tabla para actualizar.");
            return;
        }

        try {
            Material actualizado = validarYConstruirMaterial(seleccionado.getId());

            if (!confirmarAccion("Confirmar Actualización",
                    "¿Desea guardar los cambios del material ID " + seleccionado.getId() + "?")) {
                registrarLog("Actualización cancelada por el usuario.", false);
                return;
            }

            repository.actualizarMaterial(seleccionado.getId(), actualizado);
            limpiarCampos();
            cargarDatos();
            notificarExito("Material actualizado correctamente.");
        } catch (IllegalArgumentException | BibliotecaRepositoryException e) {
            notificarError(e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        if (seleccionado == null) {
            notificarError("Seleccione un material de la tabla para eliminar.");
            return;
        }

        if (!confirmarAccion("Confirmar Eliminación",
                "¿Está seguro de eliminar el material \"" + seleccionado.getTitulo() + "\" (ID: " + seleccionado.getId() + ")?")) {
            registrarLog("Eliminación cancelada por el usuario.", false);
            return;
        }

        try {
            repository.eliminarMaterial(seleccionado.getId());
            limpiarCampos();
            cargarDatos();
            notificarExito("Material eliminado correctamente.");
        } catch (BibliotecaRepositoryException e) {
            notificarError("Error al eliminar: " + e.getMessage());
        }
    }

    @FXML
    private void onBuscarPorId() {
        String idTexto = txtBuscarId.getText().trim();
        if (idTexto.isEmpty()) {
            notificarError("Ingrese un ID numérico para buscar.");
            return;
        }

        try {
            Long id = Long.parseLong(idTexto);
            Material encontrado = repository.buscarMaterialPorId(id);

            if (encontrado == null) {
                notificarError("No se encontró ningún material con el ID: " + id);
            } else {
                materiales.setAll(encontrado);
                tblMateriales.getSelectionModel().select(encontrado);
                registrarLog("Mostrando resultado para ID: " + id, false);
            }
        } catch (NumberFormatException e) {
            notificarError("El ID debe ser un número entero válido.");
        } catch (BibliotecaRepositoryException e) {
            notificarError("Error al buscar por ID: " + e.getMessage());
        }
    }

    @FXML
    private void onListarTodos() {
        txtBuscarId.clear();
        cargarDatos();
    }

    @FXML
    private void onLimpiar() {
        limpiarCampos();
        registrarLog("Formulario limpiado.", false);
    }

    private Material validarYConstruirMaterial(Long id) {
        String tipo = cbTipoMaterial.getValue();
        if (tipo == null || !TIPOS_VALIDOS.contains(tipo)) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de material válido.");
        }

        String titulo = txtTitulo.getText() == null ? "" : txtTitulo.getText().trim();
        if (titulo.isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        int anio;
        try {
            anio = Integer.parseInt(txtAnio.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El año de publicación debe ser un número entero válido.");
        }
        double costo;
        try {
            costo = Double.parseDouble(txtCosto.getText().trim());
            if (costo <= 0) {
                throw new IllegalArgumentException("El costo de reposición debe ser mayor a 0.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El costo de reposición debe ser un número válido.");
        }
        boolean disponible = chkDisponible.isSelected();
        if (TIPO_LIBRO.equals(tipo)) {
            String genero = cbGenero.getValue();
            if (genero == null || !Libro.GENEROS_VALIDOS.contains(genero)) {
                throw new IllegalArgumentException("Seleccione un género válido: " + Libro.GENEROS_VALIDOS);
            }
            return new Libro(id, disponible, titulo, anio, costo, chkTapaDura.isSelected(), genero);
        } else {
            String categoria = cbCategoria.getValue();
            if (categoria == null || !Revista.CATEGORIAS_VALIDAS.contains(categoria)) {
                throw new IllegalArgumentException("Seleccione una categoría válida: " + Revista.CATEGORIAS_VALIDAS);
            }
            return new Revista(id, disponible, titulo, anio, costo, chkEsMensual.isSelected(), categoria);
        }
    }

    private void limpiarCampos() {
        seleccionado = null;
        btnGuardar.setDisable(false);
        btnActualizar.setDisable(true);
        btnEliminar.setDisable(true);
        txtTitulo.clear();
        txtAnio.clear();
        txtCosto.clear();
        chkDisponible.setSelected(true);
        chkTapaDura.setSelected(false);
        chkEsMensual.setSelected(false);
        cbGenero.setValue(null);
        cbCategoria.setValue(null);
        tblMateriales.getSelectionModel().clearSelection();
    }

    private boolean confirmarAccion(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        Optional resultado = alert.showAndWait();
        return resultado.isPresent() && resultado.get() == ButtonType.OK;
    }

    private void notificarExito(String mensaje) {
        registrarLog(mensaje, false);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Operación Exitosa");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void notificarError(String mensaje) {
        registrarLog(mensaje, true);
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de Validación / Sistema");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void registrarLog(String mensaje, boolean esError) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle(esError
                ? "-fx-text-fill: #B00020; -fx-font-weight: bold;"
                : "-fx-text-fill: #165e20; -fx-font-weight: bold;");
    }
}