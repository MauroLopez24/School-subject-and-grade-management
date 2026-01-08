package vista.consola;

import controlador.Controlador;
import java.awt.event.ActionEvent;
import java.util.Scanner;
import vista.interfaces.IAppPrincipal;

public class AppPrincipalConsola implements IAppPrincipal {
    private Scanner teclado = new Scanner(System.in);
    private controlador.Controlador control;
    
    @Override
    public void ejecutar() {
        menu();
        System.exit(0);
    }

    @Override
    public void setControlador(Controlador control) {
        this.control = control;
    }
    
    private void menu() {
        int opcion = 99;
        while (opcion != 0) {
            opciones();
            opcion = getNumero();
            switch (opcion) {
                case 1: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IAppPrincipal.MENU_VER_MATERIAS));
                    break;
                case 2: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IAppPrincipal.MENU_NUEVA_MATERIA));
                    break;
            }
        }
        System.out.println("¡Adiós!");
    }
    
    private void opciones() {
        System.out.println("<<MENU PRINCIPAL>>");
        System.out.println("1 - Ver Lista de Materias");
        System.out.println("2 - Nueva Materia");
        System.out.println("0 - Salir del programa");
        System.out.print("Opción: ");
    }
    
    private int getNumero() {
        try {
            int valor = teclado.nextInt();
            teclado.nextLine(); // limpiar buffer
            return valor;
        } catch (Exception e) {
            System.out.println("error al ingresar datos");
            teclado.nextLine(); // limpiar buffer
        }
        return 0;
    }
}