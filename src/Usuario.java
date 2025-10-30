public class Usuario {

    private String nombre;
    private Publicacion[] prestamos;
    private int cantidadMaxPrestamos;
    private int cantidadPrestamos;

    public Usuario(String nombre, int cantidadMaxPrestamos) {
        this.nombre = nombre;
        this.cantidadMaxPrestamos = cantidadMaxPrestamos;
        this.prestamos = new Publicacion[cantidadMaxPrestamos];
        this.cantidadPrestamos = 0;
    }

    public void agregarPrestamo(Publicacion p) {
        if (cantidadPrestamos < cantidadMaxPrestamos) {
            prestamos[cantidadPrestamos] = p;
            cantidadPrestamos++;
            System.out.println("Préstamo agregado para " + nombre + ": " + p.mostrarDatos());
    }
}

    public void mostrarPrestamos() {
        System.out.println("Préstamos de " + nombre + ":");
        for (int i = 0; i < cantidadPrestamos; i++) {
            Publicacion p = prestamos[i];
            String tipo = "";

            if (p instanceof Libro) {
                tipo = ((Libro)p).getTitulo();
            } else if (p instanceof Revista) {
                tipo = ((Revista)p).getTitulo();
            }

            System.out.println(p.mostrarDatos() + " → " + tipo);
        }
    }
}
