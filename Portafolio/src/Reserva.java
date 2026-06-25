public class Reserva {

    private int numeroReserva;
    private Estudiante estudiante;
    private Salon salon;
    private String fecha;
    private String hora;
    private boolean activa;
    private Comprobante comprobante;

    public Reserva(int numeroReserva, Estudiante estudiante, Salon salon, String fecha, String hora) {
        this.numeroReserva = numeroReserva;
        this.estudiante = estudiante;
        this.salon = salon;
        this.fecha = fecha;
        this.hora = hora;
        this.activa = false;

        String numeroComprobante = "COMP-" + numeroReserva;
        String descripcion = "Reserva del salón " + salon.getNombre()
                + " realizada por " + estudiante.getNombre()
                + " para el día " + fecha + " a las " + hora;

        this.comprobante = new Comprobante(numeroComprobante, descripcion);
    }

    public int getNumeroReserva() {
        return numeroReserva;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Salon getSalon() {
        return salon;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public boolean isActiva() {
        return activa;
    }

    public Comprobante getComprobante() {
        return comprobante;
    }

    public void confirmarReserva() {
        activa = true;
        salon.reservarSalon();
    }

    public void cancelarReserva() {
        activa = false;
        salon.liberarSalon();
    }

    public void mostrarDetalle() {
        System.out.println("Reserva #" + numeroReserva);
        System.out.println("Estudiante: " + estudiante.getNombre());
        System.out.println("Salón: " + salon.getNombre());
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("Activa: " + activa);
        comprobante.mostrarComprobante();
    }
}
