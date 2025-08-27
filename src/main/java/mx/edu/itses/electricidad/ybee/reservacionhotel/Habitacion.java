package mx.edu.itses.electricidad.ybee.reservacionhotel;

public class Habitacion {

    private int numeroHabitacion;
    private String tipoHabitacion;
    private double precioPorNoche;
    private boolean disponible;
    private String nombreHuesped;
    private String fechaEntrada;
    private String fechaSalida;

    // This constructor is used when initially adding a new room to the hotel's inventory.
    public Habitacion(int numeroHabitacion, String tipoHabitacion, double precioPorNoche) {
        this.numeroHabitacion = numeroHabitacion;
        this.tipoHabitacion = tipoHabitacion;
        this.precioPorNoche = precioPorNoche;
        this.disponible = true; // A new room is always available by default.
        this.nombreHuesped = null;
        this.fechaEntrada = null;
        this.fechaSalida = null;
    }

    // Method to reserve the room.
    public void reservar(String nombreHuesped, String fechaEntrada, String fechaSalida) {
        this.nombreHuesped = nombreHuesped;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.disponible = false; // The room is no longer available.
    }

    // Method to cancel the reservation, making the room available again.
    public void cancelarReserva() {
        this.nombreHuesped = null;
        this.fechaEntrada = null;
        this.fechaSalida = null;
        this.disponible = true; // The room is now available.
    }

    // --- Getter Methods ---

    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getNombreHuesped() {
        return nombreHuesped;
    }

    public String getFechaEntrada() {
        return fechaEntrada;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }
    
    // --- Setter Methods ---
    // Note: Setters are included for flexibility, but consider if they should be
    // part of the public interface for a real-world application.

    public void setNumeroHabitacion(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    // This setter is removed to enforce logic through the reservar and cancelarReserva methods.
    // public void setDisponible(boolean disponible) {
    //     this.disponible = disponible;
    // }

    public void setNombreHuesped(String nombreHuesped) {
        this.nombreHuesped = nombreHuesped;
    }
    
    public void setFechaEntrada(String fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    @Override
    public String toString() {
        if (disponible) {
            return "---------------------------------\n" +
                   "Numero de habitacion: " + numeroHabitacion + "\n" +
                   "Tipo de Habitacion: " + tipoHabitacion + "\n" +
                   "Precio de Habitacion: $" + String.format("%.2f", precioPorNoche) + "\n" +
                   "Disponibilidad: Disponible" + "\n" +
                   "---------------------------------";
        } else {
            return "---------------------------------\n" +
                   "Numero de habitacion: " + numeroHabitacion + "\n" +
                   "Tipo de Habitacion: " + tipoHabitacion + "\n" +
                   "Precio de Habitacion: $" + String.format("%.2f", precioPorNoche) + "\n" +
                   "Disponibilidad: Reservada por " + nombreHuesped + "\n" +
                   "Fecha de Entrada: " + fechaEntrada + "\n" +
                   "Fecha de Salida: " + fechaSalida + "\n" +
                   "---------------------------------";
        }
    }
}
