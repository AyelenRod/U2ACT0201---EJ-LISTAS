package Ejercicio_1;

public class Tarea {

    private String descripcion;
    private String prioridad;
    private int valorPrioridad;

    public Tarea(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.valorPrioridad = convertirPrioridadAValor(prioridad);
    }

    //Convierte la prioridad de String a un valor numérico para ordenar.
    private int convertirPrioridadAValor(String p) {
        switch (p.toLowerCase()) {
            case "alta":
                return 1;
            case "media":
                return 2;
            case "baja":
                return 3;
            default:
                return 4;
        }
    }


    public String getDescripcion() {
        return descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public int getValorPrioridad() {
        return valorPrioridad;
    }

    //Representación en String de la tarea para mostrarla fácilmente.
    @Override
    public String toString() {
        return this.descripcion + " (Prioridad: " + this.prioridad + ")";
    }
}