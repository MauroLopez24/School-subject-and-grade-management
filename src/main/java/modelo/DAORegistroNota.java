package modelo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAORegistroNota {
    private Conexion conexionDb;
    private RegistroNota registro;
    
    public DAORegistroNota() {//cons para leer
        this.conexionDb = new Conexion();
        this.registro = new RegistroNota();
    }
    
    public DAORegistroNota(RegistroNota registro) {//const con parametros para guardar o actualizar
        this.conexionDb = new Conexion();
        this.registro = registro;
    }
    
    public void guardar() {
        try {
            String sql = "INSERT INTO registro_notas SET " +
                        "id_alumno=" + this.registro.getAlumno().getId() + ", " +
                        "id_materia=" + this.registro.getMateria().getId() + ", " +
                        "parcial1=" + this.registro.getParcial1() + ", " +
                        "parcial2=" + this.registro.getParcial2() + ", " +
                        "parcial3=" + this.registro.getParcial3() + ", " +
                        "rec1=" + this.registro.getRec1() + ", " +
                        "rec2=" + this.registro.getRec2() + ", " +
                        "rec3=" + this.registro.getRec3();
            this.conexionDb.getConsultas().execute(sql);
            System.out.println("Registro de notas guardado exitosamente");
        } catch (SQLException e) {
            System.out.println("Error al insertar registro " + e);
        }
    }
    
    // Listado ordenado ALFABÉTICAMENTE
    public ArrayList listarPorMateriaOrdenAlfabetico(int idMateria) {
        try {
            String sql = "SELECT a.id, a.apellido, a.nombre, " +
                        "GREATEST(rn.parcial1, rn.rec1) as nota1, " +//GREATEST devuele el maximo entre parcial y recu
                        "GREATEST(rn.parcial2, rn.rec2) as nota2, " +
                        "GREATEST(rn.parcial3, rn.rec3) as nota3, " +
                        "((GREATEST(rn.parcial1, rn.rec1) + GREATEST(rn.parcial2, rn.rec2) + GREATEST(rn.parcial3, rn.rec3)) / 3) as promedio " +
                        "FROM registro_notas rn " +
                        "INNER JOIN alumno a ON rn.id_alumno = a.id " +//para usar el INNER JOIN es necesario el id de la tabla de alumnos por eso lo recupero de la clase DAOAlumno
                        "WHERE rn.id_materia = " + idMateria + " " +
                        "ORDER BY a.apellido, a.nombre";
            
            ResultSet res = this.conexionDb.getConsultas().executeQuery(sql);
            ArrayList lista = new ArrayList();
            
            while (res.next()) {//recorre el ResultSet
                Object[] fila = new Object[8];
                fila[0] = res.getInt("id");
                fila[1] = res.getString("apellido");
                fila[2] = res.getString("nombre");
                fila[3] = String.format("%.2f", res.getFloat("promedio"));
                fila[4] = String.format("%.2f", res.getFloat("nota1"));
                fila[5] = String.format("%.2f", res.getFloat("nota2"));
                fila[6] = String.format("%.2f", res.getFloat("nota3"));
                fila[7] = res.getFloat("promedio") >= 6 ? "APROBADO" : "NO APROBADO";
                lista.add(fila);
            }
            return lista;
        } catch (SQLException e) {
            System.out.println("error al leer la Base de Datos ERROR: " + e.getMessage());
        }
        return null;
    }
    
    // Listado ordenado por MÉRITO (promedio descendente)
    public ArrayList listarPorMateriaOrdenMerito(int idMateria) {
        try {
            String sql = "SELECT a.id, a.apellido, a.nombre, " +
                        "GREATEST(rn.parcial1, rn.rec1) as nota1, " +
                        "GREATEST(rn.parcial2, rn.rec2) as nota2, " +
                        "GREATEST(rn.parcial3, rn.rec3) as nota3, " +
                        "((GREATEST(rn.parcial1, rn.rec1) + GREATEST(rn.parcial2, rn.rec2) + GREATEST(rn.parcial3, rn.rec3)) / 3) as promedio " +
                        "FROM registro_notas rn " +
                        "INNER JOIN alumno a ON rn.id_alumno = a.id " +
                        "WHERE rn.id_materia = " + idMateria + " " +
                        "ORDER BY promedio DESC";
            
            ResultSet res = this.conexionDb.getConsultas().executeQuery(sql);
            ArrayList lista = new ArrayList();
            
            while (res.next()) {
                Object[] fila = new Object[8];
                fila[0] = res.getInt("id");
                fila[1] = res.getString("apellido");
                fila[2] = res.getString("nombre");
                fila[3] = String.format("%.2f", res.getFloat("promedio"));
                fila[4] = String.format("%.2f", res.getFloat("nota1"));
                fila[5] = String.format("%.2f", res.getFloat("nota2"));
                fila[6] = String.format("%.2f", res.getFloat("nota3"));
                fila[7] = res.getFloat("promedio") >= 6 ? "APROBADO" : "NO APROBADO";
                lista.add(fila);
            }
            return lista;
        } catch (SQLException e) {
            System.out.println("error al leer la Base de Datos ERROR: " + e.getMessage());
        }
        return null;
    }
    
    

    public void actualizarNotaParcial(int idAlumno, int idMateria, int numeroParcial, float notaParcial, float notaRecuperacion) {
        try {
            // Primero verificar si existe el registro
            String sqlCheck = "SELECT id FROM registro_notas WHERE id_alumno=" + idAlumno + " AND id_materia=" + idMateria;
            ResultSet res = this.conexionDb.getConsultas().executeQuery(sqlCheck);
        
            if (res.next()) {
                // Ya existe, hacer UPDATE
                String sql = "UPDATE registro_notas SET ";
                switch(numeroParcial) {
                    case 1:
                        sql += "parcial1=" + notaParcial + ", rec1=" + notaRecuperacion;
                        break;
                    case 2:
                        sql += "parcial2=" + notaParcial + ", rec2=" + notaRecuperacion;
                        break;
                    case 3:
                        sql += "parcial3=" + notaParcial + ", rec3=" + notaRecuperacion;
                        break;
                }
                sql += " WHERE id_alumno=" + idAlumno + " AND id_materia=" + idMateria;
                this.conexionDb.getConsultas().execute(sql);
                System.out.println("Nota actualizada exitosamente");
            } else {
                // No existe, hacer INSERT con valores NULL en los otros parciales
                String sql = "INSERT INTO registro_notas SET " +
                            "id_alumno=" + idAlumno + ", " +
                            "id_materia=" + idMateria + ", ";
            
                switch(numeroParcial) {
                    case 1:
                        sql += "parcial1=" + notaParcial + ", rec1=" + notaRecuperacion + ", " +
                            "parcial2=NULL, rec2=NULL, parcial3=NULL, rec3=NULL";
                        break;
                    case 2:
                        sql += "parcial1=NULL, rec1=NULL, " +
                            "parcial2=" + notaParcial + ", rec2=" + notaRecuperacion + ", " +
                            "parcial3=NULL, rec3=NULL";
                        break;
                    case 3:
                        sql += "parcial1=NULL, rec1=NULL, parcial2=NULL, rec2=NULL, " +
                            "parcial3=" + notaParcial + ", rec3=" + notaRecuperacion;
                        break;
                }
                this.conexionDb.getConsultas().execute(sql);
                System.out.println("Nota insertada exitosamente");
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar nota: " + e.getMessage());
        }
    }

// Lista alumnos con sus notas de un parcial específico
    public ArrayList listarAlumnosPorParcial(int idMateria, int numeroParcial) {
        try {
            String camposParcial = "";
            switch(numeroParcial) {
                case 1:
                    camposParcial = "rn.parcial1, rn.rec1";
                    break;
                case 2:
                    camposParcial = "rn.parcial2, rn.rec2";
                    break;
                case 3:
                    camposParcial = "rn.parcial3, rn.rec3";
                    break;
            }
        
            String sql = "SELECT a.id, a.apellido, a.nombre, " + camposParcial + " " +
                        "FROM alumno a " +
                        "LEFT JOIN registro_notas rn ON a.id = rn.id_alumno AND rn.id_materia = " + idMateria + " " +
                        "WHERE a.id IN (SELECT DISTINCT id_alumno FROM registro_notas WHERE id_materia = " + idMateria + ") " +
                        "ORDER BY a.apellido, a.nombre";
        
            ResultSet res = this.conexionDb.getConsultas().executeQuery(sql);
            ArrayList lista = new ArrayList();
        
            while (res.next()) {
                Object[] fila = new Object[5];
                fila[0] = res.getInt("id");
                fila[1] = res.getString("apellido");
                fila[2] = res.getString("nombre");
            
                Object notaParcial = res.getObject(4);
                Object notaRec = res.getObject(5);
            
                fila[3] = notaParcial != null ? String.format("%.2f", res.getFloat(4)) : null;
                fila[4] = notaRec != null ? String.format("%.2f", res.getFloat(5)) : null;
            
                lista.add(fila);
            }
            return lista;
        } catch (SQLException e) {
            System.out.println("Error al leer la Base de Datos: " + e.getMessage());
        }
        return null;
    }
    
    

    public Conexion getConexionDb() {
    return this.conexionDb;
}
    
}