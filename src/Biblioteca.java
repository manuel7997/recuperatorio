public class Biblioteca {
    private String nombre;
    private Publicacion[] catalogo;
    private int cantidad;

    public Biblioteca(String nombre, int tamanio) {
        this.nombre = nombre;
        this.catalogo = new Publicacion[tamanio];
        this.cantidad = 0;
    }
    // faltaban el this.catalogo y el this.cantidad
     public void agregarPublicacion(Publicacion p) {
        if (cantidad < catalogo.length - 1) {
            catalogo[cantidad] = p;
            cantidad++;
        } else {
            System.out.println("No hay espacio disponible");
        }
    }
     public void mostrarCatalogo() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println(catalogo[i].mostrarDatos());
        }
    }
     public void ordenarPorAnioDesc() {
        for (int i = 0; i < cantidad - 1; i++) {
          for (int j = 0; j < cantidad - i - 1; j++) {
           if (catalogo[j].getAnioPublicacion() > catalogo[j + 1].getAnioPublicacion()) {
                    Publicacion aux = catalogo[j];
                    catalogo[j] = catalogo[j + 1];
                    catalogo[j + 1] = aux;
                }
            }
        }
    }
     public void buscarPorTitulo(String titulo) {
        for (int i = 0; i < cantidad; i++) {
            if (titulo.equalsIgnoreCase("Libro") && catalogo[i] instanceof Libro) {
                System.out.println(catalogo[i].mostrarDatos());
            }
        }
        // el primer error es que no esta puesto public void sino Publicacion, catalogo[i].getNombre() el error estaba en esa parte del codigo y ademas que no retornaba mostrar datos en un mensaje y faltaba esta parte && catalogo[i] instanceof Libro
    }
}
