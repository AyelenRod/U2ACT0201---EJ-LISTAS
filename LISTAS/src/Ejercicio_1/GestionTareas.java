package Ejercicio_1;

public class GestionTareas {
    public static void main(String[] args) {
        ListaTareas miLista = new ListaTareas();

        // Agregar tareas a la lista
        miLista.agregarTarea(new Tarea("Comprar leche", "media"));
        miLista.agregarTarea(new Tarea("Hacer ejercicio", "alta"));
        miLista.agregarTarea(new Tarea("Limpiar la casa", "baja"));
        miLista.agregarTarea(new Tarea("Estudiar Java", "alta"));

        // Mostrar todas las tareas y las de alta prioridad
        miLista.mostrarTodas();
        miLista.mostrarAltaPrioridad();

        // Buscar una tarea
        miLista.buscarPorDescripcion("Hacer ejercicio");
        miLista.buscarPorDescripcion("Comprar leche");

        // Completar tareas
        miLista.completarTarea("Limpiar la casa");
        miLista.completarTarea("Terminar los diagramas"); // No existe esta tarea

        // Mostrar todas las tareas nuevamente
        miLista.mostrarTodas();
    }
}