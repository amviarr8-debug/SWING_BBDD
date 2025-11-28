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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import modelo.Noticia;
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

    private Connection conectar() {
        try {
            Class.forName(driver);
            return DriverManager.getConnection(url + bd, login, password);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Conector.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;

    }

// metodo para añadir persona 
    public boolean altaPersona(Persona p) {
        boolean b = false;

        String sql = "INSERT INTO persona (dni,nombre, apellido, email, edad) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getdni());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getApellido());
            ps.setString(4, p.getEmail());
            ps.setInt(5, p.getEdad());
            int filas = ps.executeUpdate(); // ejecuta la consulta PARA INSERT
            if (filas > 0) {
                b = true; // indica si se ha ejecutado la consulta de manera correcta 
            }
        } catch (SQLException e) {
        }

        return b;
    }

    // metodo para listar los datos 
    public List<Persona> listarPersona() {
        List<Persona> lista = new ArrayList<>();

        String sql = "SELECT * FROM persona";
        ResultSet rs = null;
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            rs = ps.executeQuery(); // ResultSet obtiene de la base de datos // 
            while (rs.next()) {
                Persona p = new Persona(rs.getString("dni"), rs.getString("nombre"), rs.getString(3), rs.getString(4), rs.getInt(5)); // HAY QUE TENER MUY ENCUENTA LOS DATOS QUE ESTEN EN LA BASE DE DATOS 
                lista.add(p);
            }

        } catch (SQLException e) {
        }

        return lista;
    }

    // AÑADIR COMBOBOX A ALGUNA VISTA, FECHA PARA GESTIONAR FECHA COMO PARSEAR LOS DASTOS SELECIONADOS EN UN COMBOBOX POR EJEJMPLO EN UN DNI
    public boolean modificarPersona(Persona p) {
        boolean b = false;
        String sql = "UPDATE persona SET nombre=?, apellido=?, email=?, edad=?";

        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getEmail());
            ps.setInt(4, p.getEdad());
            int cambio = ps.executeUpdate();
            if (cambio > 0) {
                b = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return b;
    }

    public void borrarPersona(String dni) {

        String sql = "DELETE FROM persona WHERE dni=?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            ps.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(Conector.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Noticia> listarNoticias() {
        List<Noticia> lista = new ArrayList<>();
        String query = "SELECT * FROM noticias";
        ResultSet re = null;
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(query)) {
            re = ps.executeQuery();
            while (re.next()) {
                Noticia nt = new Noticia(
                        re.getInt("idNoticia"),
                        re.getString("tituloNoticia"),
                        re.getString("cuerpoNoticia"),
                        re.getString("dni"),
                        re.getString("fechaNoticia"));
                lista.add(nt);
            }

        } catch (Exception e) {
        }

        return lista;
    }

    public ArrayList<String> listaCombobox() {
        ArrayList<String> lista = new ArrayList<>();
        String query = "SELECT dni FROM persona";
        ResultSet re = null;
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(query)) {
            re = ps.executeQuery();
            while (re.next()) {
                String dni = re.getString("dni");

                lista.add(dni);
            }

        } catch (Exception e) {
        }

        return lista;

    }

    public String fechaformato(Date date) {
        String fechaFormateada = null;
        SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yy");
        fechaFormateada = formato.format(date);
        return fechaFormateada;
    }

    public Date stringFecha(String string) {
        Date fecha = null;
        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yy");
            fecha = formato.parse(string);

        } catch (ParseException e) {
            Logger.getLogger(Conector.class.getName()).log(Level.SEVERE, null, e);
        }

        return fecha;
    }

    public boolean altaNoticia(Noticia n) {
        boolean b = false;
        String query = "INSERT INTO noticias (tituloNoticia,cuerpoNoticia,dni,fechaNoticia) VALUES (?,?,?,?)";

        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, n.getTitulo());
            ps.setString(2, n.getCuerpo());
            ps.setString(3, n.getDni());
            ps.setString(4, n.getFecha());
            int filaNueva = ps.executeUpdate();
            if (filaNueva > 0) {
                b = true;
            }
        } catch (SQLException e) {
            Logger.getLogger(Conector.class.getName()).log(Level.SEVERE, null, e);
        }

        return b;
    }
}
