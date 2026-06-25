public class Comprobante {

    private String numeroComprobante;
    private String descripcion;

    public Comprobante(String numeroComprobante, String descripcion) {
        this.numeroComprobante = numeroComprobante;
        this.descripcion = descripcion;
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void mostrarComprobante() {
        System.out.println("Comprobante: " + numeroComprobante);
        System.out.println("Descripción: " + descripcion);
    }
}
