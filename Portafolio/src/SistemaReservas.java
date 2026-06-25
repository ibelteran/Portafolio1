import java.util.ArrayList;

public class SistemaReservas {

    private String nombreSistema;
    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Salon> salones;
    private ArrayList<Reserva> reservas;
    private int contadorReservas;

    public SistemaReservas(String nombreSistema) {
        this.nombreSistema = nombreSistema;
        this.estudiantes = new ArrayList<>();
        this.salones = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.contadorReservas = 1;
    }

    public String getNombreSistema() {
        return nombreSistema;
    }

    public void setNombreSistema(String nombreSistema) {
        this.nombreSistema = nombreSistema;
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void agregarSalon(Salon salon) {
        salones.add(salon);
    }

    public Reserva realizarReserva(Estudiante estudiante, Salon salon, String fecha, String hora) {
        if (salon.isDisponible()) {
            Reserva nuevaReserva = new Reserva(contadorReservas, estudiante, salon, fecha, hora);
            nuevaReserva.confirmarReserva();
            reservas.add(nuevaReserva);
            contadorReservas++;
            return nuevaReserva;
        } else {
            System.out.println("No se puede realizar la reserva. El salón no está disponible.");
            return null;
        }
    }

    public void cancelarReserva(Reserva reserva) {
        if (reserva != null) {
            reserva.cancelarReserva();
            System.out.println("La reserva fue cancelada correctamente.");
        }
    }

    public void mostrarEstudiantes() {
        System.out.println("=== Estudiantes registrados ===");

        for (Estudiante estudiante : estudiantes) {
            estudiante.mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarSalones() {
        System.out.println("=== Salones registrados ===");

        for (Salon salon : salones) {
            salon.mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarReservas() {
        System.out.println("=== Reservas registradas ===");

        for (Reserva reserva : reservas) {
            reserva.mostrarDetalle();
            System.out.println();
        }
    }
}
