public class Libro extends Publicacion {
    private String autor;

    public Libro(String titulo, String autor, int anioPublicacion){
        super(titulo, anioPublicacion);
        this.autor = autor;
    }
    public String getAutor(){
        return autor;
    }
    public void setAutor(String autor){
        this.autor = autor;
    }

    public String mostrarDatos(){
        return "Publicacion: " + getTitulo() + "-autor: " + autor + "-año: " + getAnioPublicacion();
    }
}
