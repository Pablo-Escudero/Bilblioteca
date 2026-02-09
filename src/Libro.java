public class Libro {

    private String isbn;
    private String titulo;
    private String autor;
    private int totalCopias;
    private int copiasDisponibles;

    public Libro(String isbn, String titulo, String autor, int totalCopias, int copiasDisponibles) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.totalCopias = totalCopias;
        this.copiasDisponibles = copiasDisponibles;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCopiasDisponibles() {
        return copiasDisponibles;
    }

    public void disminuirCopias(){
         copiasDisponibles--;
    }

    public void aumentarCopias(){
        copiasDisponibles++;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", totalCopias=" + totalCopias +
                ", copiasDisponibles=" + copiasDisponibles +
                '}';
    }
}
