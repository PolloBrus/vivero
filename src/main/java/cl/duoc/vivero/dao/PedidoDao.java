package cl.duoc.vivero.dao;

import cl.duoc.vivero.model.PedidosPlantas;
import java.util.List;

public interface PedidoDao {
    void insertar (PedidosPlantas pedido);
    void actualizar (PedidosPlantas pedido);
    void eliminar (int id);
    List<PedidosPlantas> listar();
}
