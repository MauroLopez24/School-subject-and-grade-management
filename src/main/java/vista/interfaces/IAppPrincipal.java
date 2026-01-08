package vista.interfaces;

public interface IAppPrincipal {
    public static final String MENU_VER_MATERIAS = "opcion ver materias";
    public static final String MENU_NUEVA_MATERIA = "opcion nueva materia";

    public void ejecutar();
    public void setControlador(controlador.Controlador control);
}