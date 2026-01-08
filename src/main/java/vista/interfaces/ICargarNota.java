package vista.interfaces;

import java.util.ArrayList;

public interface ICargarNota {
    public static final String BTN_GUARDAR_NOTA = "guardar nota";
    
    public void ejecutar();
    public void setControlador(controlador.Controlador control);
    public void setTipoParcial(int numeroParcial); // 1, 2 o 3
    public void cargarAlumnos(ArrayList alumnos);
    public int getAlumnoSeleccionadoId();
    public float getNotaParcial();
    public float getNotaRecuperacion();
}
