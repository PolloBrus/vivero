package cl.duoc.vivero.repository;

import cl.duoc.vivero.dao.CompradorDao;
import cl.duoc.vivero.dao.CompradorDaoImpl;
import cl.duoc.vivero.model.Comprador;

import java.util.List;

public class CompradorRepository {
    private final CompradorDao compradorDao = new CompradorDaoImpl();

    public List<Comprador> listar(){
        return compradorDao.listar();
    }

    public void insertar(Comprador comprador){
        compradorDao.insertar(comprador);
    }

}
