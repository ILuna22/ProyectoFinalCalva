
package gestor_operaciones;

import java.sql.*;
import conexion_DB.CConector;
import java.util.*;
import javax.swing.*;

public class CQManager {
    //////////////////        ATRIBUTOS       ////////////////////////////
    private Connection conn; 
    private Statement stmt = null; 
    private ResultSet rs = null;  
    private final CConector conector = new CConector(); 
    ArrayList<String[]> resultados; 
    
    //////////////////////////// METDOS ////////////////////////////////
    //LA CLASE QUERY MANAGER SE ESPECIALIZA EN EJECUTAR LAS 4 OPERACICIONES BASICAS DE UN CRUD//
    //CREAR(CREATE), OBTENER(RETRIEVE), ACTUALIZAR(UPDATE) Y BORRAR (DELATE)
    public ArrayList<String []> buscar_objetos(String consulta) throws SQLException{
        //1.- ABRIR CONECCION//
        conn = conector.conectar();
        try {
            resultados = new ArrayList<>();
            //CREA UN OBJETO QUE SERVIRA PARA CONTROLAR LA COSNULTA 
            stmt = conn.createStatement();
        //2.- EJECUTAR QUERY
            rs = stmt.executeQuery(consulta);
         //3.- VERIFICAR LOS DATOS 
            if (rs == null) {
                mensaje_error("ELEMNETOS NO ENCONTRADOS");
            } else {
                //AÑADIR LOS ELEMENTOS NO ENCONTRADOS AL ARRAYLIST
                while (rs.next()) {                    
                    resultados.add(new String[]{
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6),
                        rs.getString(7),
                        rs.getString(8),
                        rs.getString(9),
                        rs.getString(10),
                    });
                }
            }
            
        } catch (SQLException ex) {
            System.out.println("SQLException: "+ ex.getMessage());
            System.out.println("SQLState: "+ex.getSQLState());
            System.out.println("VendorError: "+ ex.getErrorCode());
        }finally{
            if (rs != null) {
                try {
                    rs.close();
                } catch (Exception e) {
                }
                rs = null;
            }
            if (stmt != null) {
                try {
                stmt.close();
            } catch (Exception e) {
            }
                stmt = null;
            }
            //4. CERRAR CONEXION
            conector.cerrar_conexion(conn);
        }
        return resultados;
    }
    public boolean  inserta_objeto (String consulta)throws SQLException{
    conn = conector.conectar();
        try {
            PreparedStatement pstmt = conn.prepareStatement(consulta);
            pstmt.executeUpdate();
            
            return true;
        } catch (Exception e) {
            mensaje_error("Error: " + e.getMessage());
        } finally {
            conector.cerrar_conexion(conn);
        }
        return false;
    }
    public boolean  eliminar_objeto (String consulta) throws SQLException{
       conn = conector.conectar();
        try {
            PreparedStatement pstmt = conn.prepareStatement(consulta);
            pstmt.executeUpdate();
            
            return true;
        } catch (Exception e) {
            mensaje_error("Error: " + e.getMessage());
        } finally {
            conector.cerrar_conexion(conn);
        }
        return false;
    }
    public boolean  actualizar_objeto (String consulta) throws SQLException{
    conn = conector.conectar();
        try {
            PreparedStatement pstmt = conn.prepareStatement(consulta);
            pstmt.executeUpdate();
            
            return true;
        } catch (Exception e) {
            mensaje_error("Error: " + e.getMessage());
        } finally {
            conector.cerrar_conexion(conn);
        }
        return false;
    }
    public void imprime_resultados(ArrayList<String[]> resultados){
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println(i + " "+ Arrays.toString(resultados.get(i)));
        }
        System.out.println(".........................................");
    }
    
    private void mensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "NOTIFICACIÓN", JOptionPane.PLAIN_MESSAGE);
    }

    private void mensaje_error(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "ERROR", JOptionPane.ERROR_MESSAGE);
    }

    private void mensaje_advertencia(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
    }
    
}
