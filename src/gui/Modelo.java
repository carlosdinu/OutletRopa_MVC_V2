package gui;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

public class Modelo {
    private String ip;
    private String user;
    private String password;
    private String adminPassword;
    private Connection conexion;

    public Modelo() {
        getPropValues();
    }

    public String getIp() {
        return ip;
    }
    public String getUser() {
        return user;
    }
    public String getPassword() {
        return password;
    }
    public String getAdminPassword() {
        return adminPassword;
    }

    private void getPropValues() {
        //coger datos de las variables que almacenan los datos del cuadro de dialog de opciones
    }

    private void setPropValues() {

    }

    void conectar() {
        try {
            conexion= DriverManager.getConnection("jdbc:mysql://"+ip+":3306/mibase",user,password);
        } catch (SQLException e) {
            try {
                conexion= DriverManager.getConnection("jdbc:mysql://"+ip+":3306/mibase",user,password);
                PreparedStatement statement = null;

                //leo el fichero y lo guardo en un solo String
                String code=leerFichero();
                //construyo un vector que tiene en cada componente una sentencia
                //porque yo he construido un fichero que separa con --
                String[] query=code.split("--");
                //recorremos el vector
                //una a una ejecutamos las sentencias
                for (String aQuery:query) {
                    statement=conexion.prepareStatement(aQuery);
                    statement.executeUpdate();
                }
                assert statement!=null;
                statement.close();

            } catch (SQLException | IOException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    }

    private String leerFichero() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("basedatos_java.sql"));
        String linea;
        StringBuilder stringBuilder = new StringBuilder();
        while ((linea = reader.readLine()) != null) {
            stringBuilder.append(linea);
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    void desconectar() {
        try {
            conexion.close();
            conexion=null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void insertarCamiseta(String nombre, String talla, int descuento, LocalDate fechaEntrada) {
        String sentenciaSql = "INSERT INTO camisetas(nombre, talla, descuento, fechaentrada)" + "VALUES (?, ?, ?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, talla);
            sentencia.setInt(3, descuento);
            sentencia.setDate(4, Date.valueOf(fechaEntrada));
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarPantalon(String nombre, String talla, int descuento, String tipoPantalones) {
        String sentenciaSql = "INSERT INTO pantalon(nombre, talla, descuento, tipopantalones)" + "VALUES (?, ?, ?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, talla);
            sentencia.setInt(3, descuento);
            sentencia.setString(4, tipoPantalones);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarZapato(String nombre, String talla, int descuento) {
        String sentenciaSql = "INSERT INTO pantalon(nombre, talla, descuento)" + "VALUES (?, ?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, talla);
            sentencia.setInt(3, descuento);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarEditorial() {

    }

    void modificarAutor() {

    }

    void modificarLibro() {

    }

    void borrarAutor() {

    }

    void borrarEditorial() {

    }

    void borrarLibro() {

    }

    void consultarAutor() {

    }

    void consultarEditorial() {

    }

    void consultarLibros() {

    }

    public void libroIsbnYaExiste() {

    }

    public void editorialNombreYaExiste() {

    }

    public void autorNombreYaExiste() {

    }
}