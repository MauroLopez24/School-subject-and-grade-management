package vista.consola;

import controlador.Controlador;
import java.awt.event.ActionEvent;
import java.util.Scanner;
import vista.interfaces.INuevoAlumno;

public class NuevoAlumnoConsola implements INuevoAlumno {
    private Scanner teclado = new Scanner(System.in);
    private controlador.Controlador control;
    private String nombre;
    private String apellido;
    private float parcial1, parcial2, parcial3;
    private float rec1, rec2, rec3;
    
    @Override
    public void ejecutar() {
        menu();
    }

    @Override
    public void setControlador(Controlador control) {
        this.control = control;
    }
    
    private void opciones() {
        System.out.println("<<NUEVO ALUMNO>>");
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
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, BTN_GUARDAR_ALUMNO));
                    opcion = 0; // Salir después de guardar
                    break;
            }
        }
    }
    
    private int getNumero() {
        try {
            int valor = teclado.nextInt();
            teclado.nextLine();
            return valor;
        } catch (Exception e) {
            System.out.println("error al ingresar datos");
            teclado.nextLine(); 
        }
        return 0;
    }
    
    private float getFloat() {
        try {
            float valor = teclado.nextFloat();
            teclado.nextLine(); 
            return valor;
        } catch (Exception e) {
            System.out.println("error al ingresar datos");
            teclado.nextLine(); 
        }
        return 0;
    }

    private void cargarDatos() {
        System.out.println("\n>> Nuevo Alumno:");
        
        System.out.print("Nombre: ");
        nombre = teclado.nextLine();
        
        System.out.print("Apellido: ");
        apellido = teclado.nextLine();
        
        System.out.println("\n--- NOTAS DE LOS PARCIALES ---");
        System.out.println("(use 0 si no aplica recuperación)");
        
        System.out.print("Nota 1er parcial (1-10): ");
        parcial1 = getFloat();
        
        System.out.print("Nota 1ra recuperación (0-10): ");
        rec1 = getFloat();
        
        System.out.print("Nota 2do parcial (1-10): ");
        parcial2 = getFloat();
        
        System.out.print("Nota 2da recuperación (0-10): ");
        rec2 = getFloat();
        
        System.out.print("Nota 3er parcial (1-10): ");
        parcial3 = getFloat();
        
        System.out.print("Nota 3ra recuperación (0-10): ");
        rec3 = getFloat();
        
        System.out.println("\nDatos cargados correctamente.");
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }

    @Override
    public String getApellido() {
        return this.apellido;
    }

    @Override
    public float getParcial1() {
        return this.parcial1;
    }

    @Override
    public float getParcial2() {
        return this.parcial2;
    }

    @Override
    public float getParcial3() {
        return this.parcial3;
    }

    @Override
    public float getRec1() {
        return this.rec1;
    }

    @Override
    public float getRec2() {
        return this.rec2;
    }

    @Override
    public float getRec3() {
        return this.rec3;
    }
}