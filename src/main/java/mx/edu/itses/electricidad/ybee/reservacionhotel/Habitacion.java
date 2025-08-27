package mx.edu.itses.electricidad.ybee.reservacionhotel;

public class Habitacion {

    private int numeroHabitacion;
    private String tipoHabitacion;
    private double precioPorNoche;
    private boolean disponible;
    private String nombreHuesped;
    private String fechaEntrada;
    private String fechaSalida;

    public Habitacion(int numeroHabitacion, String tipoHabitacion, double precioPorNoche) {
        this.numeroHabitacion = numeroHabitacion;
        this.tipoHabitacion = tipoHabitacion;
        this.precioPorNoche = precioPorNoche;
        this.disponible = true; 
        this.nombreHuesped = null;
        this.fechaEntrada = null;
        this.fechaSalida = null;
    }

    public void reservar(String nombreHuesped, String fechaEntrada, String fechaSalida) {
        this.nombreHuesped = nombreHuesped;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.disponible = false; 
    }

    public void cancelarReserva() {
        this.nombreHuesped = null;
        this.fechaEntrada = null;
        this.fechaSalida = null;
        this.disponible = true; 
    }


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
    

    public void setNumeroHabitacion(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }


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
