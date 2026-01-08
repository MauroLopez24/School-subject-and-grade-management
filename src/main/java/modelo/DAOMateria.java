package modelo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOMateria {
    private Conexion conexionDb;
    private Materia materia;
    
    public DAOMateria() {//constructor sin parametros para cuando quiero leer desde base de datos
        this.conexionDb = new Conexion();
        this.materia = new Materia();
    }
    
    public DAOMateria(Materia materia) {//cons con parametros para cuando quiero guardar o actualizar el objeto
        this.conexionDb = new Conexion();
        this.materia = materia;
    }
    
    public void guardar() {
        try {
            String sql = "INSERT INTO materia SET nombre='" + this.materia.getNombre() + "' ";
            this.conexionDb.getConsultas().execute(sql);
            System.out.println("Materia guardada exitosamente");
        } catch (SQLException e) {
            System.out.println("Error al insertar registro " + e);
        }
    }
    
    public ArrayList listarMaterias() { 
        try {
            String sql = "SELECT id, nombre FROM materia ORDER BY nombre";
            System.out.println("QUERY: " + sql);
            ResultSet res = this.conexionDb.getConsultas().executeQuery(sql);//devuelve la tabla de la base de datos
            System.out.println("Query ejecutada satisfactoriamente");
        
            ArrayList lista = new ArrayList(); 
            while (res.next()) {//mueve el puntero dentro del ResultSet hazta que recibe false y luego sale o sea la recorre
                Object[] fila = new Object[2];
                fila[0] = res.getInt("id");
                fila[1] = res.getString("nombre");
                lista.add(fila);  
            }
            return lista;
        } catch (SQLException e) {
            System.out.println("error al leer la Base de Datos ERROR: " + e.getMessage());
        }
        return null;
    }
    
    public Materia buscarPorId(int id) {
        try {
            String sql = "SELECT id, nombre FROM materia WHERE id=" + id;
            ResultSet res = this.conexionDb.getConsultas().executeQuery(sql);
            if (res.next()) {
                Materia m = new Materia();
                m.setId(res.getInt("id"));
                m.setNombre(res.getString("nombre"));
                return m;
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar materia: " + e.getMessage());
        }
        return null;
    }
}