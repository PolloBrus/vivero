package cl.duoc.vivero.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/vivero";
    private static final String USUARIO= "root";
    private static final String CLAVE = "";

    public static Connection getConexion()throws SQLException{
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }
    public static void cerrar(Connection con){
        if ( con != null ){
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexion con la base de datos: " + e.getMessage());
            }
        }
    }
}
