package controlador;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import modelo.*;
import vista.consola.*;
import vista.interfaces.*;
import vistas.swing.*;

public class Controlador implements ActionListener {
    private IAppPrincipal appPrincipal;
    private IListaMaterias vistaListaMaterias;
    private INuevaMateria vistaNuevaMateria;
    private IListaAlumnos vistaListaAlumnos;
    private INuevoAlumno vistaNuevoAlumno;
    private ICargarNota vistaCargarNota;
    
    private int materiaSeleccionadaId = 0;
    private int numeroParcialActual = 0;

    public Controlador(String tipo) {
        switch (tipo) {
            case "consola":
                appPrincipal = new AppPrincipalConsola();
                vistaListaMaterias = new ListaMateriasConsola();
                vistaNuevaMateria = new NuevaMateriaConsola();
                vistaListaAlumnos = new ListaAlumnosConsola();
                vistaNuevoAlumno = new NuevoAlumnoConsola();
                vistaCargarNota = new CargarNotaConsola();
                break;
            case "swing":
                appPrincipal = new AppPrincipal();
                vistaListaMaterias = new ListaMaterias();
                vistaNuevaMateria = new NuevaMateria();
                vistaListaAlumnos = new ListaAlumnos();
                vistaNuevoAlumno = new NuevoAlumno();
                vistaCargarNota = new CargarNota();
                break;
        }
    }

    public void ejecutar() {
        appPrincipal.setControlador(this);
        appPrincipal.ejecutar();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        // === MENU PRINCIPAL ===
        if (e.getActionCommand().equals(IAppPrincipal.MENU_VER_MATERIAS)) {
            vistaListaMaterias.setControlador(this);
            DAOMateria daoMateria = new DAOMateria();
            vistaListaMaterias.cargarMaterias(daoMateria.listarMaterias());
            vistaListaMaterias.ejecutar();
        }
        
        if (e.getActionCommand().equals(IAppPrincipal.MENU_NUEVA_MATERIA)) {
            vistaNuevaMateria.setControlador(this);
            vistaNuevaMateria.ejecutar();
        }
        
        // === NUEVA MATERIA ===
        if (e.getActionCommand().equals(INuevaMateria.BTN_GUARDAR_MATERIA)) {
            System.out.println("click en guardar materia");
            System.out.println("Materia ingresada: " + vistaNuevaMateria.getNombreMateria());
            
            Materia nuevaMateria = new Materia();
            nuevaMateria.setNombre(vistaNuevaMateria.getNombreMateria());
            
            DAOMateria daoMateria = new DAOMateria(nuevaMateria);
            daoMateria.guardar();
        }
        
        // === LISTA DE MATERIAS ===
        if (e.getActionCommand().equals(IListaMaterias.BTN_VER_ALUMNOS)) {
            materiaSeleccionadaId = vistaListaMaterias.getMateriaSeleccionadaId();
            
            if (materiaSeleccionadaId > 0) {
                vistaListaAlumnos.setControlador(this);
                cargarAmbasTablas();
                vistaListaAlumnos.ejecutar();
            } else {
                System.out.println("Debe seleccionar una materia");
            }
        }
        
        // === LISTA DE ALUMNOS ===
        if (e.getActionCommand().equals(IListaAlumnos.BTN_NUEVO_ALUMNO)) {
            vistaNuevoAlumno.setControlador(this);
            vistaNuevoAlumno.ejecutar();
        }
        
        if (e.getActionCommand().equals(IListaAlumnos.BTN_CARGAR_PARCIAL1)) {
            numeroParcialActual = 1;
            abrirVistaCargarNota(1);
        }
        
        if (e.getActionCommand().equals(IListaAlumnos.BTN_CARGAR_PARCIAL2)) {
            numeroParcialActual = 2;
            abrirVistaCargarNota(2);
        }
        
        if (e.getActionCommand().equals(IListaAlumnos.BTN_CARGAR_PARCIAL3)) {
            numeroParcialActual = 3;
            abrirVistaCargarNota(3);
        }
        
        // === NUEVO ALUMNO ===
        if (e.getActionCommand().equals(INuevoAlumno.BTN_GUARDAR_ALUMNO)) {
            System.out.println("click en guardar alumno");
            
            // Guardar alumno primero
            Alumno nuevoAlumno = new Alumno();
            nuevoAlumno.setNombre(vistaNuevoAlumno.getNombre());
            nuevoAlumno.setApellido(vistaNuevoAlumno.getApellido());
            
            DAOAlumno daoAlumno = new DAOAlumno(nuevoAlumno);
            daoAlumno.guardar();
            
            // Obtener el ID del alumno recién creado
            int idAlumno = daoAlumno.obtenerUltimoId();
            nuevoAlumno.setId(idAlumno);
            
            // Buscar la materia
            DAOMateria daoMateria = new DAOMateria();
            Materia materia = daoMateria.buscarPorId(materiaSeleccionadaId);
            
            // Guardar el registro de notas (con todas las notas NULL inicialmente)
            RegistroNota nuevoRegistro = new RegistroNota();
            nuevoRegistro.setAlumno(nuevoAlumno);
            nuevoRegistro.setMateria(materia);
            nuevoRegistro.setParcial1(0);
            nuevoRegistro.setParcial2(0);
            nuevoRegistro.setParcial3(0);
            nuevoRegistro.setRec1(0);
            nuevoRegistro.setRec2(0);
            nuevoRegistro.setRec3(0);
            
            DAORegistroNota daoRegistro = new DAORegistroNota(nuevoRegistro);
            
            try {
                // Insertar registro vacío
                String sql = "INSERT INTO registro_notas SET " +
                            "id_alumno=" + idAlumno + ", " +
                            "id_materia=" + materiaSeleccionadaId + ", " +
                            "parcial1=NULL, parcial2=NULL, parcial3=NULL, " +
                            "rec1=NULL, rec2=NULL, rec3=NULL";
                daoRegistro.getConexionDb().getConsultas().execute(sql);
                System.out.println("Alumno registrado. Use las opciones de cargar notas para agregar las calificaciones.");
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            
            // Recargar AMBAS tablas
            cargarAmbasTablas();
        }
        
        // === CARGAR NOTA ===
        if (e.getActionCommand().equals(ICargarNota.BTN_GUARDAR_NOTA)) {
            int idAlumno = vistaCargarNota.getAlumnoSeleccionadoId();
            float notaParcial = vistaCargarNota.getNotaParcial();
            float notaRec = vistaCargarNota.getNotaRecuperacion();
            
            if (idAlumno > 0 && notaParcial >= 0 && notaParcial <= 10) {
                DAORegistroNota daoRegistro = new DAORegistroNota();
                daoRegistro.actualizarNotaParcial(idAlumno, materiaSeleccionadaId, numeroParcialActual, notaParcial, notaRec);
                
                // Recargar la vista de notas
                vistaCargarNota.cargarAlumnos(daoRegistro.listarAlumnosPorParcial(materiaSeleccionadaId, numeroParcialActual));
                
                // También recargar las tablas de la lista de alumnos
                cargarAmbasTablas();
            } else {
                System.out.println("Datos inválidos. Verifique que la nota esté entre 0 y 10.");
            }
        }
    }
    
    // Método auxiliar para cargar ambas tablas
    private void cargarAmbasTablas() {
        DAORegistroNota daoRegistro = new DAORegistroNota();
        vistaListaAlumnos.cargarDatosAlfabetico(daoRegistro.listarPorMateriaOrdenAlfabetico(materiaSeleccionadaId));
        vistaListaAlumnos.cargarDatosMerito(daoRegistro.listarPorMateriaOrdenMerito(materiaSeleccionadaId));
    }
    
    // Método auxiliar para abrir la vista de cargar notas
    private void abrirVistaCargarNota(int numeroParcial) {
        vistaCargarNota.setControlador(this);
        vistaCargarNota.setTipoParcial(numeroParcial);
        
        DAORegistroNota daoRegistro = new DAORegistroNota();
        vistaCargarNota.cargarAlumnos(daoRegistro.listarAlumnosPorParcial(materiaSeleccionadaId, numeroParcial));
        
        vistaCargarNota.ejecutar();
    }
}


/*
la craga de notas debe ser en mas de una materia, no en una sola
cargar nota por nota (no las 3 juntas)
*/





