package Ejercicio_1;

import java.util.ArrayList;
import java.util.Iterator;


public class ListaTareas {
    private ArrayList<Tarea> tareas;

    public ListaTareas() {
        this.tareas = new ArrayList<>();
    }

   //Agregar Tareas
    public void agregarTarea(Tarea nuevaTarea) {
        // insertar en orden
        int i = 0;
        // Busca la posición correcta basada en el valor de prioridad
        while (i < tareas.size() && tareas.get(i).getValorPrioridad() <= nuevaTarea.getValorPrioridad()) {
            i++;
        }
        // Inserta la tarea en la posición encontrada
        tareas.add(i, nuevaTarea);

        System.out.println("Tarea agregada: " + nuevaTarea.getDescripcion());
    }


    //Tareas completadas
    public void completarTarea(String descripcion) {
        Iterator<Tarea> iter = tareas.iterator();
        boolean encontrada = false;

        while (iter.hasNext()) {
            Tarea t = iter.next();
            // Comparamos ignorando mayúsculas/minúsculas
            if (t.getDescripcion().equalsIgnoreCase(descripcion)) {
                iter.remove();
                System.out.println("Tarea completada (eliminada): " + descripcion);
                encontrada = true;
                break;
            }
        }

        if (!encontrada) {
            System.out.println("Error: No se encontró la tarea '" + descripcion + "' para completar.");
        }
    }

    //Mostrar tareas pendientes
    public void mostrarTodas() {
        System.out.println("\n--- Lista de Tareas Pendientes ---");
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        // Tareas ordenadas
        for (Tarea t : tareas) {
            System.out.println("- " + t);
        }
        System.out.println("------------------------------------");
    }

    // Buscar tarea por descripción
    public void buscarPorDescripcion(String descripcion) {
        System.out.println("\n--- Buscando tarea: '" + descripcion + "' ---");
        boolean encontrada = false;
        for (Tarea t : tareas) {
            if (t.getDescripcion().equalsIgnoreCase(descripcion)) {
                System.out.println("Tarea encontrada: " + t);
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            System.out.println("Tarea no encontrada.");
        }
    }

    // Mostrar tareas de alta prioridad
    public void mostrarAltaPrioridad() {
        System.out.println("\n--- Tareas de Prioridad ALTA ---");
        boolean hayAltas = false;
        for (Tarea t : tareas) {
            if (t.getPrioridad().equalsIgnoreCase("alta")) {
                System.out.println("- " + t);
                hayAltas = true;
            }
        }
        if (!hayAltas) {
            System.out.println("No hay tareas de alta prioridad.");
        }
    }
}