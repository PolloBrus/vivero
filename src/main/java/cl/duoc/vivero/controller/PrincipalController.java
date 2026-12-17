package cl.duoc.vivero.controller;
import cl.duoc.vivero.model.PedidosPlantas;
import cl.duoc.vivero.dao.PersistenciaException;
import cl.duoc.vivero.repository.PedidoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PrincipalController {
    @FXML private TextField txtBuscar;
    @FXML private Label lblMensaje;

    @FXML private TableView<PedidosPlantas> tabla;
    @FXML private TableColumn<PedidosPlantas,String> colCodigo;
    @FXML private TableColumn<PedidosPlantas,String> colTipo;
    @FXML private TableColumn<PedidosPlantas,String> colComprador;
    @FXML private TableColumn<PedidosPlantas,String> colEstado;
    @FXML private TableColumn<PedidosPlantas,Double> colValor;

    private final PedidoRepository pedidoRepository = new PedidoRepository();
    private final ObservableList<PedidosPlantas> listaPedidos = FXCollections.observableArrayList();
    private List<PedidosPlantas> todosLosPedidos = new ArrayList<>();

    @FXML
    public void initialize(){
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colComprador.setCellValueFactory(new PropertyValueFactory<>("nombreComprador"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        tabla.setItems(listaPedidos);
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> filtrarPedidos());
        cargarPedidos();

    }
    private void cargarPedidos(){
        try {
            todosLosPedidos = pedidoRepository.listar();
            filtrarPedidos();
            mostrarExito("Pedidos cargados: "+ todosLosPedidos.size());

        }catch (PersistenciaException e){
            mostrarError(e.getMessage());
        }
    }
    private void filtrarPedidos(){
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();
        listaPedidos.clear();
        for (PedidosPlantas p : todosLosPedidos){
            if (p.getCodigo().toLowerCase().contains(texto)||p.getNombreComprador().toLowerCase().contains(texto)){
                listaPedidos.add(p);
            }
        }
    }

    @FXML
    private void insertarPedido(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/vivero/view/formulario-view.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Nuevo Pedido");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            cargarPedidos();
        }catch (IOException e){
            mostrarError("No se pudo abrir el formulario");
        }

    }
    @FXML
    private void actualizarPedido(){
        PedidosPlantas seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null){
            mostrarError("Seleccione un pedido");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/vivero/view/formulario-view.fxml"));
            Parent root = loader.load();
            FormularioController controller = loader.getController();
            controller.cargarPedido(seleccionado);
            Stage stage = new Stage();
            stage.setTitle("Editar Pedido");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            cargarPedidos();
        }catch (IOException e){
            mostrarError("No se pudo abrir el formulario");
        }

    }
    @FXML
    private void eliminarPedido(){
        PedidosPlantas seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null){
            mostrarError("Seleccione un pedido");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar Pedido");
        confirmacion.setHeaderText("Desea eliminar el pedido " +seleccionado.getCodigo() + "?");
        if (confirmacion.showAndWait().get() == ButtonType.OK){
            try {
                pedidoRepository.eliminar(seleccionado.getId());
                cargarPedidos();
                mostrarExito("Pedido eliminado");
            }catch (PersistenciaException e){
                mostrarError(e.getMessage());
            }
        }

    }
    private void mostrarError(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: red;");
        lblMensaje.setText(mensaje);
    }
    private void mostrarExito(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: green;");
        lblMensaje.setText(mensaje);
    }

}
