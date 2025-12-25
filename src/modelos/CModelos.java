/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import gestor_operaciones.CQManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import principal.Proyecto;

/**
 * La clase modelo contiene todos los metodos con las consultas necesarias para
 * comunicarse con la base de datos.
 */
public class CModelos {

    private ArrayList<String[]> resultados;

    private CQManager mng = new CQManager();

    public ArrayList<String[]> obtiene_datos_modelo() throws SQLException {
        String consulta = "SELECT * FROM `encuestas` WHERE 1;";
        return resultados = mng.buscar_objetos(consulta);
        // return resultados;
    }

    public void inserta_dato(int id, String pregunta,
                                            String re1, String re2, String re3, String re4,
                                            int d1, int d2, int d3,  int d4) {
        String consulta = "INSERT INTO encuestas (id, nombre, matricula, edad) VALUES"
                + " ('"+id+ "','"
                + pregunta + "','"
                + re1 + "','"
                + re2 + "','"
                + re3 + "','"
                + re4 + "','"
                + d1 + "','"
                + d2 + "','"
                + d3 + "','"
                + d4 + "');";
               

        try {
            if (mng.inserta_objeto(consulta)) {
                mensaje("INSERCCION CORRECTA");
            } else {
                mensaje("INSERCCION INCORRECTA");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Proyecto.class.getName()).log(Level.SEVERE, null, ex);
        }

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
