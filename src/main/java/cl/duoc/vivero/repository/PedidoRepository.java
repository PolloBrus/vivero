package cl.duoc.vivero.repository;

import cl.duoc.vivero.dao.PedidoDao;
import cl.duoc.vivero.dao.PedidoDaoImpl;
import cl.duoc.vivero.model.PedidosPlantas;

import java.util.List;

public class PedidoRepository {
    private final PedidoDao pedidoDao = new PedidoDaoImpl();


    public List<PedidosPlantas> listar(){
        return pedidoDao.listar();
    }

    public void insertar (PedidosPlantas pedido){
        pedidoDao.insertar(pedido);

    }
    public void actualizar (PedidosPlantas pedido){
        pedidoDao.actualizar(pedido);
    }
    public void eliminar (int id){
        pedidoDao.eliminar(id);
    }
}
