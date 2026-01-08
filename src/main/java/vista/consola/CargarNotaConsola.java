package vista.consola;

import controlador.Controlador;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Scanner;
import vista.interfaces.ICargarNota;

public class CargarNotaConsola implements ICargarNota {
    private Scanner teclado = new Scanner(System.in);
    private controlador.Controlador control;
    private ArrayList<Object[]> listadoAlumnos;
    private int numeroParcial;
    private int alumnoSeleccionadoId;
    private float notaParcial;
    private float notaRecuperacion;
    
    @Override
    public void ejecutar() {
        menu();
    }

    @Override
    public void setControlador(Controlador control) {
        this.control = control;
    }

    @Override
    public void setTipoParcial(int numeroParcial) {
        this.numeroParcial = numeroParcial;
    }

    @Override
    public void cargarAlumnos(ArrayList alumnos) {
        this.listadoAlumnos = alumnos;
    }

    @Override
    public int getAlumnoSeleccionadoId() {
        return this.alumnoSeleccionadoId;
    }

    @Override
    public float getNotaParcial() {
        return this.notaParcial;
    }

    @Override
    public float getNotaRecuperacion() {
        return this.notaRecuperacion;
    }
    
    private void menu() {
        int opcion = 99;
        while (opcion != 0) {
            mostrarAlumnos();
            opciones();
            opcion = getNumero();
            switch (opcion) {
                case 1: 
                    cargarNota(); 
                    break;
            }
        }
    }
    
    private void mostrarAlumnos() {
        System.out.println("\n<<CARGAR NOTAS - PARCIAL " + numeroParcial + ">>");
        
        if (listadoAlumnos == null || listadoAlumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados en esta materia.");
        } else {
            System.out.println("┌────┬────────────────┬────────────────┬──────────────┬──────────────┐");
            System.out.println("│ ID │ APELLIDO       │ NOMBRE         │ NOTA PARCIAL │ RECUPERACIÓN │");
            System.out.println("├────┼────────────────┼────────────────┼──────────────┼──────────────┤");
            
            for (int i = 0; i < listadoAlumnos.size(); i++) {
                Object[] fila = listadoAlumnos.get(i);
                System.out.printf("│ %-2s │ %-14s │ %-14s │ %-12s │ %-12s │\n",
                    fila[0], // ID
                    truncar(fila[1].toString(), 14), // Apellido
                    truncar(fila[2].toString(), 14), // Nombre
                    fila[3] != null ? fila[3] : "Sin nota",
                    fila[4] != null ? fila[4] : "Sin nota"
                );
            }
            System.out.println("└────┴────────────────┴────────────────┴──────────────┴──────────────┘");
        }
    }
    
    private String truncar(String texto, int maxLength) {
        if (texto.length() <= maxLength) {
            return texto;
        }
        return texto.substring(0, maxLength - 3) + "...";
    }
    
    private void opciones() {
        System.out.println("\n1 - Cargar/Actualizar Nota");
        System.out.println("0 - Volver");
        System.out.print("Opción: ");
    }
    
    private void cargarNota() {
        System.out.print("\nIngrese el ID del alumno: ");
        alumnoSeleccionadoId = getNumero();
        
        if (alumnoSeleccionadoId <= 0) {
            System.out.println("ID inválido");
            return;
        }
        
        System.out.print("Nota del Parcial " + numeroParcial + " (1-10): ");
        notaParcial = getFloat();
        
        System.out.print("Nota de Recuperación (0 si aprobó): ");
        notaRecuperacion = getFloat();
        
        // Disparar evento para guardar
        control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, BTN_GUARDAR_NOTA));
        
        System.out.println("\n✓ Nota guardada exitosamente");
    }
    
    private int getNumero() {
        try {
            int valor = teclado.nextInt();
            teclado.nextLine(); // limpiar buffer
            return valor;
        } catch (Exception e) {
            System.out.println("Error al ingresar datos");
            teclado.nextLine(); // limpiar buffer
        }
        return 0;
    }
    
    private float getFloat() {
        try {
            float valor = teclado.nextFloat();
            teclado.nextLine(); // limpiar buffer
            return valor;
        } catch (Exception e) {
            System.out.println("Error al ingresar datos");
            teclado.nextLine(); // limpiar buffer
        }
        return 0;
    }
}