package cl.duoc.vivero.dao;
import cl.duoc.vivero.conexion.ConexionBD;
import cl.duoc.vivero.model.Comprador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompradorDaoImpl implements CompradorDao {
    @Override
    public List<Comprador> listar() {
        List<Comprador> lista = new ArrayList<>();
        String sql = "select id,codigo,nombre FROM comprador";
        try
            (Connection con = ConexionBD.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                lista.add(new Comprador(rs.getInt("id"),rs.getString("codigo"),rs.getString("nombre")));
                }
            }catch (SQLException e){
            throw new PersistenciaException("Error al obtener la lista de compradores" + e.getMessage());

        }
        return lista;
    }
    @Override
    public void insertar(Comprador comprador) {
        String sql = "INSERT INTO comprador (codigo,nombre) VALUES (?,?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,comprador.getCodigo());
            ps.setString(2, comprador.getNombre());
            int filas = ps.executeUpdate();
                if (filas == 0){
                throw  new PersistenciaException("No se puede insertar un comprador");
            }
        }catch (SQLException e){
            throw new PersistenciaException("Error al insertar comprador" + e.getMessage());
        }
    }
}

