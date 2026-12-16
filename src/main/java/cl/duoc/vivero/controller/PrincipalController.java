package cl.duoc.vivero.controller;
import cl.duoc.vivero.dao.PedidoDao;
import cl.duoc.vivero.dao.PedidoDaoImpl;
import cl.duoc.vivero.model.PedidosPlantas;
import cl.duoc.vivero.dao.PersistenciaException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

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

    private final PedidoDao pedidoDao = new PedidoDaoImpl();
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
            todosLosPedidos = pedidoDao.listar();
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

    }
    @FXML
    private void actualizarPedido(){

    }
    @FXML
    private void eliminarPedido(){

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
