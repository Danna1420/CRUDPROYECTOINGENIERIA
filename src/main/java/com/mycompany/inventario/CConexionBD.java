/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventario;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author nacho
 */
public class CConexionBD {
    
    Connection conectar= null;
    
    String usuario="root";
    String contrasena="2303";
    String bd= "bd_productos";
    String ip="localhost";
    String puerto="3306";
    
    String cadena ="jdbc:mysql://"+ip+":"+ puerto+"/"+bd;
    
    public Connection establecerConexion(){
    
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(cadena,usuario,contrasena);
            //JOptionPane.showMessageDialog(null,"La conexiòn fue exitosa");
            
           
        } catch (Exception e) {
        JOptionPane.showMessageDialog(null,"La conexiòn NO fue exitosa, error: "+ e.toString());
        }
        return conectar;
    
    }
    
    public void cerrarConexion(){
    
        try {
            if (conectar!= null && !conectar.isClosed()){
                conectar.close();
                //JOptionPane.showMessageDialog(null,"La conexiòn fue cerrada");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"No se logrò cerrar la conexiòn, error: "+ e.toString());
        }
    }
    
    
}
