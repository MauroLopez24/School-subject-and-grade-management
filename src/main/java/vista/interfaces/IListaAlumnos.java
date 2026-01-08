package vista.interfaces;

import java.util.ArrayList;

public interface IListaAlumnos {
    public static final String BTN_NUEVO_ALUMNO = "nuevo alumno";
    public static final String BTN_CARGAR_PARCIAL1 = "cargar parcial 1";
    public static final String BTN_CARGAR_PARCIAL2 = "cargar parcial 2";
    public static final String BTN_CARGAR_PARCIAL3 = "cargar parcial 3";
    
    public void ejecutar();
    public void setControlador(controlador.Controlador control);
    public void cargarDatosAlfabetico(ArrayList alumnos);
    public void cargarDatosMerito(ArrayList alumnos);
}