package modelo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOAlumno {
    private Conexion conexionDb;//maneja la conexion a base de datos
    private Alumno alumno;//alumno asociado al DAO
    
    public DAOAlumno() {//constructor sin parametros para crear nueva conexion y un alumno vacio
        this.conexionDb = new Conexion();
        this.alumno = new Alumno();
    }
    
    public DAOAlumno(Alumno alumno) {//el constr recibe alumno pq se usa cuando se quiere guardar el object e nbase de datos
        this.conexionDb = new Conexion();//nueva conexio
        this.alumno = alumno;//se carg alumno desde la vista
    }
    
    public void guardar() {
        try {
            String sql = "INSERT INTO alumno SET nombre='" + this.alumno.getNombre() + 
                        "', apellido='" + this.alumno.getApellido() + "' ";
            this.conexionDb.getConsultas().execute(sql);
            System.out.println("Alumno guardado exitosamente");
        } catch (SQLException e) {
            System.out.println("Error al insertar registro " + e);
        }
    }
    
    public int obtenerUltimoId() {
        try {
            String sql = "SELECT MAX(id) as ultimo_id FROM alumno";//selecciono el id para poder crear la tabla de regidtro notas
            ResultSet res = this.conexionDb.getConsultas().executeQuery(sql);
            if (res.next()) {
                return res.getInt("ultimo_id");
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener último ID: " + e.getMessage());
        }
        return 0;
    }
}