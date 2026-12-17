package cl.duoc.vivero.dao;

import cl.duoc.vivero.model.Comprador;
import java.util.List;

public interface CompradorDao {
    List<Comprador> listar();
    void insertar(Comprador comprador);
}
