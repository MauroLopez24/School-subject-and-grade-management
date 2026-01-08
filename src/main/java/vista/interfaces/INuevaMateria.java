package vista.interfaces;

public interface INuevaMateria {
    public static final String BTN_GUARDAR_MATERIA = "guardar materia";

    public void ejecutar();
    public void setControlador(controlador.Controlador control);
    public String getNombreMateria();
}