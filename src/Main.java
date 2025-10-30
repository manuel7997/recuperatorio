public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Villa Mercedes", 40);
        Publicacion p1 = new Libro("Cien años de soledad", "Gabriel Garcia Marquez", 1970);
        Publicacion p2 = new Revista("El Grafico", 33, 1980);
        Publicacion p3 = new Libro("El principito", "Antoine", 1978);
        Publicacion p4 = new Revista("Ole", 20, 1998);

        biblioteca.agregarPublicacion(p1);
        biblioteca.agregarPublicacion(p2);
        biblioteca.agregarPublicacion(p3);
        biblioteca.agregarPublicacion(p4);

        biblioteca.ordenarPorAnioDesc();
        System.out.println("Ordenado por año");
        biblioteca.mostrarCatalogo();

        Usuario u1 = new Usuario("Ana", 3);

        Publicacion l1 = new Libro("Gol", "Victor Hugo", 1986);
        Publicacion r1 = new Revista("Nacion", 34, 1990);

        u1.agregarPrestamo(l1);
        u1.agregarPrestamo(r1);

        u1.mostrarPrestamos();
    }
}


