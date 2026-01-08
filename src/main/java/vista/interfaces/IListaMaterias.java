package vista.interfaces;

import java.util.ArrayList;

public interface IListaMaterias {
    public static final String BTN_VER_ALUMNOS = "ver alumnos de materia";
    
    public void ejecutar();
    public void setControlador(controlador.Controlador control);
    public void cargarMaterias(ArrayList materias);
    public int getMateriaSeleccionadaId();
}