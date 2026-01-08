package vista.consola;

import controlador.Controlador;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Scanner;
import vista.interfaces.IListaAlumnos;

public class ListaAlumnosConsola implements IListaAlumnos {
    private Scanner teclado = new Scanner(System.in);
    private controlador.Controlador control;
    private ArrayList listadoAlumnos;
    
    @Override
    public void ejecutar() {
        menu();
    }
    
    private void menu() {
        int opcion = 99;
        while (opcion != 0) {
            mostrarAlumnos();
            opciones();
            opcion = getNumero();
            switch (opcion) {
                case 1: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IListaAlumnos.BTN_NUEVO_ALUMNO));
                    break;
                case 2: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IListaAlumnos.BTN_CARGAR_PARCIAL1));
                    break;
                case 3: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IListaAlumnos.BTN_CARGAR_PARCIAL2));
                    break;
                case 4: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IListaAlumnos.BTN_CARGAR_PARCIAL3));
                    break;
            }
        }
    }
    
    private void mostrarAlumnos() {
        System.out.println("<<LISTA DE ALUMNOS>>");
        
        if (listadoAlumnos == null || listadoAlumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados en esta materia.");
        } else {
            System.out.println("┌────┬──────────────────┬──────────────────┬──────────┬─────────┬─────────┬─────────┬─────────────┐");
            System.out.println("│ ID │ APELLIDO         │ NOMBRE           │ PROMEDIO │ NOTA 1  │ NOTA 2  │ NOTA 3  │ ESTADO      │");
            System.out.println("├────┼──────────────────┼──────────────────┼──────────┼─────────┼─────────┼─────────┼─────────────┤");
            
            for (int i = 0; i < listadoAlumnos.size(); i++) {
                Object[] fila = (Object[]) listadoAlumnos.get(i);
                System.out.printf("│ %-2s │ %-16s │ %-16s │ %-8s │ %-7s │ %-7s │ %-7s │ %-11s │\n",
                    fila[0], // ID
                    truncar(fila[1].toString(), 16), // Apellido
                    truncar(fila[2].toString(), 16), // Nombre
                    fila[3], // Promedio
                    fila[4], // Nota Final 1
                    fila[5], // Nota Final 2
                    fila[6], // Nota Final 3
                    fila[7]  // Estado
                );
            }
            System.out.println("└────┴──────────────────┴──────────────────┴──────────┴─────────┴─────────┴─────────┴─────────────┘");
        }
    }
    
    private String truncar(String texto, int maxLength) {
        if (texto.length() <= maxLength) {
            return texto;
        }
        return texto.substring(0, maxLength - 3) + "...";
    }
    
    private void opciones() {
        System.out.println("\n1 - Nuevo Alumno");
        System.out.println("2 - Cargar Notas Parcial 1");
        System.out.println("3 - Cargar Notas Parcial 2");
        System.out.println("4 - Cargar Notas Parcial 3");
        System.out.println("0 - Volver");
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

    @Override
    public void setControlador(Controlador control) {
        this.control = control;
    }

    @Override
    public void cargarDatosAlfabetico(ArrayList alumnos) {
        this.listadoAlumnos = alumnos;
    }

    @Override
    public void cargarDatosMerito(ArrayList alumnos) {
        // En consola solo mostramos una lista
        this.listadoAlumnos = alumnos;
    }
}