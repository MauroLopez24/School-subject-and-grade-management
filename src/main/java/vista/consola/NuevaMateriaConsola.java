package vista.consola;

import controlador.Controlador;
import java.awt.event.ActionEvent;
import java.util.Scanner;
import vista.interfaces.INuevaMateria;

public class NuevaMateriaConsola implements INuevaMateria {
    private Scanner teclado = new Scanner(System.in);
    private controlador.Controlador control;
    private String nombreMateria;
    
    @Override
    public void ejecutar() {
        menu();
    }

    @Override
    public void setControlador(Controlador control) {
        this.control = control;
    }
    
    private void opciones() {
        System.out.println("<<NUEVA MATERIA>>");
        System.out.println("1 - Cargar Datos");
        System.out.println("2 - Guardar");
        System.out.println("0 - Volver");
        System.out.print("Opción: ");
    }
    
    private void menu() {
        int opcion = 99;
        while (opcion != 0) {
            opciones();
            opcion = getNumero();
            switch (opcion) {
                case 1: 
                    cargarDatos(); 
                    break;
                case 2: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, BTN_GUARDAR_MATERIA));
                    opcion = 0; // Salir después de guardar
                    break;
            }
        }
    }
    
    private int getNumero() {
        try {
            int valor = teclado.nextInt();
            teclado.nextLine(); // limpio buffer
            return valor;
        } catch (Exception e) {
            System.out.println("error al ingresar datos");
            teclado.nextLine(); // limpio buffer
        }
        return 0;
    }

    private void cargarDatos() {
        System.out.println("\n>> Nueva Materia:");
        System.out.print("Nombre de la materia: ");
        nombreMateria = teclado.nextLine();
    }

    @Override
    public String getNombreMateria() {
        return this.nombreMateria;
    }
}