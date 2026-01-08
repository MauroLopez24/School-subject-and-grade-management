package vista.consola;

import controlador.Controlador;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Scanner;
import vista.interfaces.IAppPrincipal;
import vista.interfaces.IListaMaterias;

public class ListaMateriasConsola implements IListaMaterias {
    private Scanner teclado = new Scanner(System.in);
    private controlador.Controlador control;
    private ArrayList listadoMaterias;
    private int materiaSeleccionadaId = 0;
    
    @Override
    public void ejecutar() {
        menu();
    }
    
    private void menu() {
        int opcion = 99;
        while (opcion != 0) {
            mostrarMaterias();
            opciones();
            opcion = getNumero();
            switch (opcion) {
                case 1: 
                    seleccionarMateria();
                    if (materiaSeleccionadaId > 0) {
                        control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IListaMaterias.BTN_VER_ALUMNOS));
                    }
                    break;
                case 2: 
                    control.actionPerformed(new ActionEvent(control, ActionEvent.ACTION_PERFORMED, IAppPrincipal.MENU_NUEVA_MATERIA));
                    break;
            }
        }
    }
    
    private void mostrarMaterias() {
        System.out.println("<<LISTA DE MATERIAS>>");
        
        if (listadoMaterias == null || listadoMaterias.isEmpty()) {
            System.out.println("No hay materias registradas.");
        } else {
            System.out.println("ID | MATERIA");
            System.out.println("---+------------------------");
            for (int i = 0; i < listadoMaterias.size(); i++) {
                Object[] fila = (Object[]) listadoMaterias.get(i);
                System.out.printf("%-3s| %s\n", fila[0], fila[1]);
            }
        }
    }
    
    private void opciones() {
        System.out.println("\n1 - Ver Alumnos de una Materia");
        System.out.println("2 - Nueva Materia");
        System.out.println("0 - Volver al Menú Principal");
        System.out.print("Opción: ");
    }
    
    private void seleccionarMateria() {
        System.out.print("\nIngrese el ID de la materia: ");
        materiaSeleccionadaId = getNumero();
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

    @Override
    public void setControlador(Controlador control) {
        this.control = control;
    }

    @Override
    public void cargarMaterias(ArrayList materias) {
        this.listadoMaterias = materias;
    }

    @Override
    public int getMateriaSeleccionadaId() {
        return materiaSeleccionadaId;
    }
}