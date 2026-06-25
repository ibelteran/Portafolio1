public class Main {

    public static void main(String[] args) {

        SistemaReservas sistema = new SistemaReservas("Sistema de Reservas de Salones de Estudio");

        Estudiante estudiante1 = new Estudiante("118240567", "Ibel Terán", "ibel.teran@estudiante.com");
        Estudiante estudiante2 = new Estudiante("207890345", "María González", "maria.gonzalez@estudiante.com");

        Salon salon1 = new Salon("S-101", "Salón de Estudio 1", 8);
        Salon salon2 = new Salon("S-202", "Salón de Estudio 2", 12);

        sistema.agregarEstudiante(estudiante1);
        sistema.agregarEstudiante(estudiante2);

        sistema.agregarSalon(salon1);
        sistema.agregarSalon(salon2);

        Reserva reserva1 = sistema.realizarReserva(estudiante1, salon1, "28/06/2026", "10:00 a.m.");
        Reserva reserva2 = sistema.realizarReserva(estudiante2, salon2, "28/06/2026", "2:00 p.m.");

        sistema.mostrarEstudiantes();
        sistema.mostrarSalones();
        sistema.mostrarReservas();

        sistema.cancelarReserva(reserva1);

        System.out.println("=== Reservas después de cancelar una reserva ===");
        sistema.mostrarReservas();
    }
}