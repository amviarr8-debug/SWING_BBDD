/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;


import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import modelo.Persona;

// LO PRIMERO QUE HACEMS ES CREAR EL CONECTOR A LA BASE DE DATOS 
public class Conector {
    private final String bd = "demo_crud";
    private final String url = "jdbc:mysql://localhost/";
    private final String driver = "com.mysql.cj.jdbc.Driver";
    private final String login = "root";
    private final String password = "";
    

    public Conector() {
    }
    
    private Connection conectar (){
        try {
            Class.forName(driver);
            return DriverManager.getConnection(url+bd, login, password); 
       } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Conector.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
        
        
    }
    
    

// metodo para añadir persona 
    public boolean altaPersona(Persona p ) {
        boolean b = false;
        
        String sql = "INSERT INTO persona (nombre, apellido, email, edad) VALUES (?, ?, ?, ?)";
        
        try(Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getEmail());
            ps.setInt(4, p.getEdad());
            int filas = ps.executeUpdate(); // ejecuta la consulta PARA INSERT
            if (filas > 0){
                b = true; // indica si se ha ejecutado la consulta de manera correcta 
            }
        } catch (SQLException e) {
        }

        return b;
    }
    
    // metodo para listar los datos 
    
    public List<Persona> listarPersona(){
      List<Persona> lista = new ArrayList<>();
      
      String sql = "SELECT * FROM persona"; 
      ResultSet rs = null;
        try(Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            rs = ps.executeQuery(); // ResultSet obtiene de la base de datos // 
            while(rs.next()){
            Persona p = new Persona(rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5)); // HAY QUE TENER MUY ENCUENTA LOS DATOS QUE ESTEN EN LA BASE DE DATOS 
            lista.add(p);        
            }

        } catch (SQLException e) {
        }

      return lista;
    }    
// -------------------- FALTAN METODOS PARA EDITAR PERSONAS Y BORRAR --- NECESITO LAS CONSULTAS SQL PARA PREPARESTATEMENT 
    // AÑADIR COMBOBOX A ALGUNA VISTA, FECHA PARA GESTIONAR FECHA COMO PARSEAR LOS DASTOS SELECIONADOS EN UN COMBOBOX POR EJEJMPLO EN UN DNI
    // hacer JOpane de confirmacion de salida 

    public boolean  modificarPersona() {
        boolean b = false;
        String sql = "UPDATE persona SET nombre=?, apellido=?, email=?, edad=? WHERE id=?";
        
        try(Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(0, login);
            
            
        } catch (Exception e) {
        }
        
        
        
        
        return b;
    }
}


