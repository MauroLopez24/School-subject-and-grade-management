package vista.interfaces;

public interface INuevoAlumno {
    public static final String BTN_GUARDAR_ALUMNO = "guardar alumno";

    public void ejecutar();
    public void setControlador(controlador.Controlador control);
    
    public String getNombre();
    public String getApellido();
    public float getParcial1();
    public float getParcial2();
    public float getParcial3();
    public float getRec1();
    public float getRec2();
    public float getRec3();
}