import Usuarios.Usuario;

public class Prestamo {
    private String idPrestamo;
    private Usuario usuario;
    private Libro libro;
    private int diasPrestamo;
    private EstadoPrestamo estado;

    public Prestamo(String idPrestamo, Usuario usuario, Libro libro) {
        this.idPrestamo = idPrestamo;
        this.usuario = usuario;
        this.libro = libro;
        this.estado = EstadoPrestamo.ACTIVO;
    }

    public String getIdPrestamo() {
        return idPrestamo;
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }

    public Libro getLibro() {
        return libro;
    }

    public Prestamo(EstadoPrestamo estado) {
        this.estado = estado;
    }

    public void marcarDevuelto(){
        estado = EstadoPrestamo.DEVULETO;
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "estado=" + estado +
                ", diasPrestamo=" + diasPrestamo +
                ", libro=" + libro +
                ", usuario=" + usuario +
                ", idPrestamo='" + idPrestamo + '\'' +
                '}';
    }
}
