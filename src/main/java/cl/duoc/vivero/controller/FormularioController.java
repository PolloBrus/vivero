package cl.duoc.vivero.controller;
import cl.duoc.vivero.dao.PersistenciaException;
import cl.duoc.vivero.model.Comprador;
import cl.duoc.vivero.model.PedidosPlantas;
import cl.duoc.vivero.model.PlantaInterior;
import cl.duoc.vivero.model.PlantinHuerto;
import cl.duoc.vivero.repository.CompradorRepository;
import cl.duoc.vivero.repository.PedidoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.time.LocalDate;

public class FormularioController {
    @FXML private Label lblMensaje;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<Comprador> cmbComprador;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtCantidad;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private TextField txtDiametro;
    @FXML private ComboBox <String> cmbLuz;
    @FXML private ComboBox <String> cmbEspecie;
    @FXML private ComboBox <String> cmbTemporada;
    @FXML private TextField txtCodigoComprador;
    @FXML private TextField txtNombreComprador;

    private final PedidoRepository pedidoRepository = new PedidoRepository();
    private final CompradorRepository compradorRepository = new CompradorRepository();

    @FXML
    public void initialize(){
        cmbTipo.getItems().addAll("Planta de Interior","Plantin de Huerto");
        cmbEstado.getItems().addAll("Registrado","En proceso","Listo","Cerrado");
        cmbLuz.getItems().addAll("baja","media","alta");
        cmbEspecie.getItems().addAll("tomate","lechuga","albahaca");
        cmbTemporada.getItems().addAll("primavera","verano","otoño");

        activarCamposSegunTipo(null);
        cmbTipo.setOnAction(e -> activarCamposSegunTipo(cmbTipo.getValue()));

        cmbEstado.setValue("Registrado");
        cmbEstado.setDisable(true);
        dpFecha.setValue(LocalDate.now());

        cargarCompradores();
    }

    private void cargarCompradores(){
        try {
            cmbComprador.getItems().setAll(compradorRepository.listar());

        }catch (PersistenciaException e){
            mostrarError(e.getMessage());
        }
    }

    private void activarCamposSegunTipo(String tipo){
        boolean esInterior = "Planta de Interior".equals(tipo);
        boolean esHuerto = "Plantin de Huerto".equals(tipo);
        txtDiametro.setDisable(!esInterior);
        cmbLuz.setDisable(!esInterior);
        cmbEspecie.setDisable(!esHuerto);
        cmbTemporada.setDisable(!esHuerto);

    }

    private void mostrarError(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: red;");
        lblMensaje.setText(mensaje);
    }
    private void mostrarExito(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: green;");
        lblMensaje.setText(mensaje);
    }

    @FXML
    private void registrarComprador(){
        String codigo = txtCodigoComprador.getText() == null ? "" : txtCodigoComprador.getText().trim();
        String nombre = txtNombreComprador.getText() == null ? "" : txtNombreComprador.getText().trim();

        if (codigo.isEmpty()){
            mostrarError("El codigo no puede estar vacio");
            txtCodigoComprador.requestFocus();
            return;


        }
        if (nombre.isEmpty()){
            mostrarError("El nombre no puede estar vacio");
            txtNombreComprador.requestFocus();
            return;
        }
        try {
            Comprador comprador = new Comprador(0,codigo,nombre);
            compradorRepository.insertar(comprador);
            cargarCompradores();
            for (Comprador c : cmbComprador.getItems()){
                if (c.getCodigo().equals(codigo)){
                    cmbComprador.setValue(c);
                }
            }
            txtCodigoComprador.clear();
            txtNombreComprador.clear();
            mostrarExito("Comprador registrado");

        }catch (IllegalArgumentException e){
            mostrarError(e.getMessage());

        }catch (PersistenciaException e){
            mostrarError(e.getMessage());
        }
    }

    private PedidosPlantas leerFormulario(){
        String tipo = cmbTipo.getValue();
        if (tipo == null){
            mostrarError("Seleccione un tipo");
            return null;
        }
        String codigo = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim();
        if (codigo.isEmpty()){
            mostrarError("El codigo no puede estar vacio");
            return null;
        }
        Comprador comprador = cmbComprador.getValue();
        if (comprador == null){
            mostrarError("El comprador no puede estar vacio");
            return null;
        }
        LocalDate fecha = dpFecha.getValue();
        if (fecha == null){
            mostrarError("La fecha no puede estar vacia");
            return null;
        }
        String descripcion = txtDescripcion.getText() == null ? "" : txtDescripcion.getText().trim();
        if (descripcion.isEmpty()){
            mostrarError("La descripcion no puede estar vacia");
            return null;
        }
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());

        }catch (NumberFormatException e){
            mostrarError("La cantidad debe ser un numero entero");
            txtCantidad.requestFocus();
            return null;
        }
        String estado = cmbEstado.getValue();
        if ("Planta de Interior".equals(tipo) ){
            int diametro;
            try {
                diametro = Integer.parseInt(txtDiametro.getText().trim());
            }catch (NumberFormatException e){
                mostrarError("El diametro debe ser numerico");
                txtDiametro.requestFocus();
                return null;
            }
            String luz = cmbLuz.getValue();
            if (luz == null){
                mostrarError("Seleccione una luz");
                return null;
            }
        return new PlantaInterior(0,codigo,descripcion,fecha,cantidad,estado,comprador,diametro,luz);
    }else  {
            String especie = cmbEspecie.getValue();
            if (especie == null){
            mostrarError("Seleccione una especie");
            return null;
        }
            String temporada = cmbTemporada.getValue();
            if (temporada == null){
            mostrarError("Seleccione una temporada");
            return null;}

        return new PlantinHuerto(0,codigo,descripcion,fecha,cantidad,estado,comprador,especie,temporada);
        }
    }

    @FXML
    private void guardarPedido(){
        try {
            PedidosPlantas pedido = leerFormulario();
            if (pedido == null) {
                return;
            }

            if (pedidoEditando == null) {
                int cantidadPedidos = 0;
                for (PedidosPlantas p : pedidoRepository.listar()) {
                    if (p.getComprador().getId() == pedido.getComprador().getId()) {
                        cantidadPedidos++;
                    }
                }
                if (cantidadPedidos >= 5) {
                    mostrarError("El comprador ya tiene 5 pedidos, no se pueden registrar mas");
                    return;
                }
                pedidoRepository.insertar(pedido);

            } else {
                pedido.setId(pedidoEditando.getId());
                pedidoRepository.actualizar(pedido);
            }

            cerrarVentana();
        }catch (IllegalArgumentException e){
            mostrarError(e.getMessage());
        }catch (PersistenciaException e){
            mostrarError(e.getMessage());
        }
    }

@FXML
    private void cancelar(){
    cerrarVentana();

}

    private void cerrarVentana(){
        Stage stage = (Stage) lblMensaje.getScene().getWindow();
        stage.close();
    }

    private PedidosPlantas pedidoEditando = null;

    public void cargarPedido(PedidosPlantas p){
        pedidoEditando = p;
        txtCodigo.setText(p.getCodigo());
        for (Comprador c: cmbComprador.getItems()){
            if(c.getCodigo().equals(p.getComprador().getCodigo())){
                cmbComprador.setValue(c);
            }
        }
        dpFecha.setValue(p.getFechaRegistro());
        txtDescripcion.setText(p.getDescripcion());
        txtCantidad.setText(String.valueOf(p.getCantidad()));
        cmbEstado.setValue(p.getEstado());
        cmbEstado.setDisable(false);

        if(p instanceof PlantaInterior){
            PlantaInterior pi = (PlantaInterior) p;
            cmbTipo.setValue("Planta de Interior");
            activarCamposSegunTipo(cmbTipo.getValue());
            txtDiametro.setText(String.valueOf(pi.getDiametroMaceta()));
            cmbLuz.setValue(pi.getLuzRequerida());
        }else if (p instanceof PlantinHuerto){
            PlantinHuerto ph = (PlantinHuerto) p;
            cmbTipo.setValue("Plantin de Huerto");
            cmbEspecie.setValue(ph.getEspecie());
            activarCamposSegunTipo(cmbTipo.getValue());
            cmbTemporada.setValue(ph.getTemporada());
        }
        txtCodigo.setEditable(false);
        cmbTipo.setDisable(true);
    }
}
