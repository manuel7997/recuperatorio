public class Revista extends Publicacion { 
    private int numeroEdicion;

    public Revista(String titulo, int numeroEdicion, int anioPublicacion){
        super(titulo, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
    }
    public int getNumeroEdicion(){
        return numeroEdicion;
    }
    public void setNumeroEdicion(int numeroEdicion){
        this.numeroEdicion = numeroEdicion;
    }

    public String mostrarDatos(){
        return "Publicacion: " + getTitulo() + "-numero edicion: " + numeroEdicion + "-año: " + getAnioPublicacion();
    }
}
