package mx.edu.itses.electricidad.ybee.reservacionhotel;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ReservacionHotel {

    private static ArrayList<Habitacion> habitaciones = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        agregarHabitacion();
                        break;
                    case 2:
                        registrarReserva();
                        break;
                    case 3:
                        cancelarReserva();
                        break;
                    case 4:
                        listarHabitacionesDisponibles();
                        break;
                    case 5:
                        buscarReserva();
                        break;
                    case 6:
                        calcularTotalDeReserva();
                        break;
                    case 7:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                scanner.nextLine();
                opcion = 0;
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Sistema de Reservación de Hotel ---");
        System.out.println("1. Agregar habitacion");
        System.out.println("2. Registrar reserva");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Listar habitaciones disponibles");
        System.out.println("5. Buscar reserva");
        System.out.println("6. Calcular total de reserva");
        System.out.println("7. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarHabitacion() {
        System.out.println("\n--- Agregar habitación ---");
        System.out.print("Número de habitación: ");
        int numeroHabitacion = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Tipo de habitación (individual, doble, suite): ");
        String tipoHabitacion = scanner.nextLine();

        double precio = -1;
        while (precio <= 0) {
            try {
                System.out.print("Precio por noche: ");
                precio = scanner.nextDouble();
                if (precio <= 0) {
                    System.out.println("El precio debe ser un número positivo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un precio válido.");
                scanner.nextLine();
                precio = -1;
            }
        }
        scanner.nextLine();

        Habitacion nuevaHabitacion = new Habitacion(numeroHabitacion, tipoHabitacion, precio);
        habitaciones.add(nuevaHabitacion);
        System.out.println("Habitación agregada con éxito.");
    }

    private static void registrarReserva() {
        System.out.println("\n--- Registrar reserva ---");
        System.out.print("Ingrese el número de la habitación a reservar: ");
        int numeroReserva = scanner.nextInt();
        scanner.nextLine();

        Habitacion habitacion = buscarHabitacionPorNumero(numeroReserva);

        if (habitacion != null && habitacion.isDisponible()) {
            System.out.print("Nombre del huésped: ");
            String nombreHuesped = scanner.nextLine();
            System.out.print("Fecha de entrada (dd/mm/aaaa): ");
            String fechaEntrada = scanner.nextLine();
            System.out.print("Fecha de salida (dd/mm/aaaa): ");
            String fechaSalida = scanner.nextLine();

            habitacion.reservar(nombreHuesped, fechaEntrada, fechaSalida);
            System.out.println("\n¡Reserva registrada con éxito!");
        } else if (habitacion != null && !habitacion.isDisponible()) {
            System.out.println("La habitación ya está reservada.");
        } else {
            System.out.println("Error: No se encontró una habitación con ese número.");
        }
    }

    private static void cancelarReserva() {
        System.out.println("\n--- Cancelar reserva ---");
        System.out.print("Ingresa el número de la habitación de la reserva a cancelar: ");
        int numeroHabitacion = scanner.nextInt();
        scanner.nextLine();

        Habitacion habitacion = buscarHabitacionPorNumero(numeroHabitacion);

        if (habitacion != null && !habitacion.isDisponible()) {
            habitacion.cancelarReserva();
            System.out.println("Reserva cancelada con éxito.");
        } else if (habitacion != null && habitacion.isDisponible()) {
            System.out.println("La habitación no tiene una reserva activa.");
        } else {
            System.out.println("Error: No se encontró una habitación con ese número.");
        }
    }

    private static void listarHabitacionesDisponibles() {
        System.out.println("\n--- Listar habitaciones disponibles ---");
        System.out.println("Habitaciones disponibles:");
        boolean encontrado = false;
        for (Habitacion habitacion : habitaciones) {
            if (habitacion.isDisponible()) {
                System.out.println(habitacion.toString());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay habitaciones disponibles en este momento.");
        }
    }

    private static void buscarReserva() {
        System.out.println("\n--- Buscar reserva ---");
        System.out.print("Ingresa el nombre del huésped para buscar la reserva: ");
        String nombreHuesped = scanner.nextLine();

        boolean encontrado = false;
        for (Habitacion habitacion : habitaciones) {
            if (habitacion.getNombreHuesped() != null && habitacion.getNombreHuesped().equalsIgnoreCase(nombreHuesped)) {
                System.out.println("Reserva encontrada:");
                System.out.println(habitacion.toString());
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron reservas para el huésped: " + nombreHuesped);
        }
    }

    private static void calcularTotalDeReserva() {
        System.out.println("\n--- Calcular total de reserva ---");
        System.out.print("Ingresa el número de la habitación para calcular el total: ");
        int numeroHabitacion = scanner.nextInt();
        scanner.nextLine();

        Habitacion habitacion = buscarHabitacionPorNumero(numeroHabitacion);

        if (habitacion != null && !habitacion.isDisponible()) {
            System.out.printf("El costo por noche de la habitación %d es: $%.2f\n", habitacion.getNumeroHabitacion(), habitacion.getPrecioPorNoche());
        } else if (habitacion != null && habitacion.isDisponible()) {
            System.out.println("La habitación no tiene una reserva activa para calcular el total.");
        } else {
            System.out.println("Error: No se encontró una habitación con ese número.");
        }
    }

    private static Habitacion buscarHabitacionPorNumero(int numero) {
        for (Habitacion habitacion : habitaciones) {
            if (habitacion.getNumeroHabitacion() == numero) {
                return habitacion;
            }
        }
        return null;
    }
}
