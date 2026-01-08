package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {
    private String servidor = "";
    private String usuario = "";
    private String clave = "";
    private String basededatos = "";

    private Connection conexion;//obj que mantiene la conexion abierta
    private Statement consultas;//permite ejecutar sql sobre la conexon

    public Conexion() {
        try {
            Class.forName("com.mysql.jdbc.Driver");//registro el driver jdbc
            String url = "jdbc:mysql://" + servidor + "/" + basededatos;
            conexion = DriverManager.getConnection(url, usuario, clave);//abre conexion a mysql
            consultas = conexion.createStatement();//crea un estado para ejecutar consultas
            System.out.println("conectado a BD");
        } catch (ClassNotFoundException e) {
            System.out.println("No se encuentra el Driver");
        } catch (SQLException e) {
            System.out.println("no se conecto" + e);
        }
    }

    public Statement getConsultas() {
        return consultas;
    }
}