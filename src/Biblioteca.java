import Usuarios.Usuario;
import Usuarios.exceptions.*;

public class Biblioteca {
    private Libro[] catalogo;
    private int numLibros;
    private Usuario[] usuarios;
    private int numUsuarios;
    private Prestamo[] prestamos;
    private int numPrestamos;

    public Biblioteca(int capLibros, int capUsuarios, int capPrestamos) {
        catalogo = new Libro[capLibros];
        usuarios = new Usuario[capUsuarios];
        prestamos = new Prestamo[capPrestamos];
    }

    public void agregarLibro(Libro libro){ //AL ARREGLO DE CATALOGO LIBROS[] LE AUMENTAMOS UN NUMERO DE LIBROS Y LO IGUALAMOS A LIBRO
        catalogo[numLibros++] = libro;
    }

    public void registrarUsuario( Usuario usuario){ //AL ARREGLO DE USUARIO[] LE AGREGAMOS NUMERO DE USUARIOS E IGUALAMOS A VARIABLE usuario
        usuarios[numUsuarios++] = usuario;
    }

    private Usuario buscarUsuario(String userId) {//BUSCAMOS EN EL ARREGLO DE USUARIO[] SI EL USUARIO QUE QIUEREMOS COINCIDE CON EL QUE ESTE EN EL ARREGLO
        for (int i = 0; i < numUsuarios; i++) {
            if (usuarios[i].getId().equals(userId)) {
                return usuarios[i];
            }
        }
        return null;
    }

    private Libro buscarLibro(String isbn){ //BUSCAMOS EN EL ARREGLO DE LIBRO[] SI COINCIDE EL ISBN QUE REMOS BUSCAR CON EL DEL ARREGLO
        for (int i = 0; i <= numLibros; i++) {
            if (catalogo[i].getIsbn().equals(isbn)){
                return catalogo[i];
            }
        }
        return null;
    }

    public String prestar(String userId, String isbn, int dias)
            throws Exception {

        Usuario usuario = buscarUsuario(userId);
        if (usuario == null)
            throw new UsuarioNoExisteException("Usuario no existe");

        Libro libro = buscarLibro(isbn);
        if (libro == null)
            throw new LibroNoExisteException("Libro no existe");

        if (dias <= 0)
            throw new DiasPrestamoInvalidosException("Días inválidos");

        if (dias > usuario.getMaxDiasPrestamo())
            throw new DiasPrestamoInvalidosException("Excede máximo permitido");

        if (libro.getCopiasDisponibles() == 0)
            throw new CopiaNoDisponibleException("No hay copias disponibles");

        if (numPrestamos >= prestamos.length)
            throw new CapacidadLlenaException("Arreglo lleno");

        String id = "PR-" + (numPrestamos + 1);

         Prestamo prestamo = new Prestamo(id, usuario, libro); //PREGUNTAR

        libro.disminuirCopias();
        prestamos[numPrestamos++] = prestamo;

        return id;
    }

    public void devolver(String idPrestamo)
            throws Exception {

        Prestamo prestamo = null;

        for (int i = 0; i < numPrestamos; i++) {
            if (prestamos[i].getIdPrestamo().equals(idPrestamo)) {
                prestamo = prestamos[i];
                break;
            }
        }

        if (prestamo == null)
            throw new PrestamoYaDevueltoException("No existe préstamo");

        if (prestamo.getEstado() == EstadoPrestamo.DEVULETO)
            throw new PrestamoYaDevueltoException("Ya fue devuelto");

        prestamo.marcarDevuelto();
        prestamo.getLibro().aumentarCopias();
    }

    public void listarLibrosDisponibles() {
        System.out.println("📚 Libros disponibles:");
        for (int i = 0; i < numLibros; i++) {
            if (catalogo[i].getCopiasDisponibles() > 0)
                System.out.println(catalogo[i]);
        }
    }

    public void listarPrestamosActivos() {
        System.out.println("📌 Préstamos activos:");
        for (int i = 0; i < numPrestamos; i++) {
            if (prestamos[i].getEstado() == EstadoPrestamo.ACTIVO)
                System.out.println(prestamos[i]);
        }
    }


}
