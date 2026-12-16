package cl.duoc.vivero.dao;
    import cl.duoc.vivero.conexion.ConexionBD;
    import cl.duoc.vivero.model.*;

    import java.sql.*;
    import java.util.ArrayList;
import java.util.List;

public class PedidoDaoImpl implements PedidoDao{
    @Override
    public List<PedidosPlantas> listar(){
        List<PedidosPlantas> listaPedidos = new ArrayList<>();
        List<Comprador> compradores = new CompradorDaoImpl().listar();

        String sql = "SELECT * FROM pedido ORDER BY id";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            int tipo;
            while (rs.next()){
                tipo = rs.getInt("id_tipo");
                Comprador comprador = null;
                for (Comprador c : compradores){
                    if (c.getId() == rs.getInt("id_comprador")){
                        comprador = c;
                    }

                }
                if ( tipo == 1){
                    PlantaInterior pi = new PlantaInterior(
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha_registro").toLocalDate(),
                            rs.getInt("cantidad"),
                            rs.getString("estado"),
                            comprador,
                            rs.getInt("diametro_maceta"),
                            rs.getString("luz_requerida")
                    );
                    listaPedidos.add(pi);
                }
                else if (tipo == 2){
                    PlantinHuerto ph = new PlantinHuerto(
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha_registro").toLocalDate(),
                            rs.getInt("cantidad"),
                            rs.getString("estado"),
                            comprador,
                            rs.getString("especie"),
                            rs.getString("temporada")
                    );
                    listaPedidos.add(ph);
                }
            }
        }
    catch (SQLException e){
        throw new PersistenciaException("Error al listar los pedidos de la base de datos" + e.getMessage());
        }
        return listaPedidos;
    }
    @Override
    public void eliminar (int id){
        String sql = "DELETE FROM pedido WHERE id=?";
        try (Connection con = ConexionBD.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            int filas = ps.executeUpdate();
            if ( filas == 0){
                throw new PersistenciaException("No se encontro el pedido");
            }
        }catch (SQLException e){
                throw new PersistenciaException("Error al eliminar el pedido" + e.getMessage());
                }
     }

     @Override
     public void insertar (PedidosPlantas pedido){
        if ( pedido instanceof PlantaInterior){
            PlantaInterior pi = (PlantaInterior) pedido;
            String sql = "INSERT INTO pedido(codigo,id_tipo,id_comprador,descripcion,fecha_registro,cantidad,estado,diametro_maceta,luz_requerida) VALUES (?,?,?,?,?,?,?,?,?)";
            try (Connection con = ConexionBD.getConexion();
                 PreparedStatement ps = con.prepareStatement(sql)){
                ps.setString(1,pi.getCodigo());
                ps.setInt(2,1);
                ps.setInt(3,pi.getComprador().getId());
                ps.setString(4,pi.getDescripcion());
                ps.setDate(5, Date.valueOf(pi.getFechaRegistro()));
                ps.setInt(6,pi.getCantidad());
                ps.setString(7,pi.getEstado());
                ps.setInt(8, pi.getDiametroMaceta());
                ps.setString(9, pi.getLuzRequerida());
                ps.executeUpdate();
            }catch (SQLException e){
                throw new PersistenciaException("Error al insertar el pedido" + e.getMessage());
            }

        }else if ( pedido instanceof PlantinHuerto){
            PlantinHuerto ph = (PlantinHuerto) pedido;
            String sql = "INSERT INTO pedido(codigo,id_tipo,id_comprador,descripcion,fecha_registro,cantidad,estado,especie,temporada) VALUES (?,?,?,?,?,?,?,?,?)";
            try (Connection con = ConexionBD.getConexion();
                 PreparedStatement ps = con.prepareStatement(sql)){
                ps.setString(1,ph.getCodigo());
                ps.setInt(2,2);
                ps.setInt(3,ph.getComprador().getId());
                ps.setString(4,ph.getDescripcion());
                ps.setDate(5, Date.valueOf(ph.getFechaRegistro()));
                ps.setInt(6,ph.getCantidad());
                ps.setString(7,ph.getEstado());
                ps.setString(8, ph.getEspecie());
                ps.setString(9, ph.getTemporada());
                ps.executeUpdate();
            }catch (SQLException e){
                throw new PersistenciaException("Error al insertar el pedido" + e.getMessage());
            }

        }
     }

@Override
public void actualizar (PedidosPlantas pedido){
    if ( pedido instanceof PlantaInterior){
        PlantaInterior pi = (PlantaInterior) pedido;
        String sql = "UPDATE pedido SET codigo=?,id_tipo=?,id_comprador=?,descripcion=?,fecha_registro=?,cantidad=?,estado=?,diametro_maceta=?,luz_requerida=? WHERE id=? ";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,pi.getCodigo());
            ps.setInt(2,1);
            ps.setInt(3,pi.getComprador().getId());
            ps.setString(4,pi.getDescripcion());
            ps.setDate(5, Date.valueOf(pi.getFechaRegistro()));
            ps.setInt(6,pi.getCantidad());
            ps.setString(7,pi.getEstado());
            ps.setInt(8, pi.getDiametroMaceta());
            ps.setString(9, pi.getLuzRequerida());
            ps.setInt(10,pi.getId());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("Error al actualizar el pedido" + e.getMessage());
        }

    }else if ( pedido instanceof PlantinHuerto){
        PlantinHuerto ph = (PlantinHuerto) pedido;
        String sql = "UPDATE pedido SET codigo=?,id_tipo=?,id_comprador=?,descripcion=?,fecha_registro=?,cantidad=?,estado=?,especie=?,temporada=? WHERE id=? ";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,ph.getCodigo());
            ps.setInt(2,2);
            ps.setInt(3,ph.getComprador().getId());
            ps.setString(4,ph.getDescripcion());
            ps.setDate(5, Date.valueOf(ph.getFechaRegistro()));
            ps.setInt(6,ph.getCantidad());
            ps.setString(7,ph.getEstado());
            ps.setString(8, ph.getEspecie());
            ps.setString(9, ph.getTemporada());
            ps.setInt(10,ph.getId());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("Error al actualizar el pedido" + e.getMessage());
        }

        }
    }
}

