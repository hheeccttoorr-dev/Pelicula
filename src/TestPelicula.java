// Clase de prueba
public class TestPelicula {
    public static void main(String[] args) {
        // Creamos una película
        Pelicula pelicula = new Pelicula("Origen", "Christopher Nolan", 148);

        // La mostramos por pantalla
        System.out.println("Datos de la pelicula");
        pelicula.mostrarInformacion();

        // Modificamos el título y el director con los setters
        pelicula.setTitulo("Interstellar");
        pelicula.setDirector("Christopher Nolan");
        // Probamos una duración no válida (negativa): el setter lanza una
        // IllegalArgumentException, la capturamos con try-catch y mostramos su mensaje
        try{
            pelicula.setDuracionMinutos(-10);
        }
        catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        // Ahora cambiamos la duración por un valor válido
        pelicula.setDuracionMinutos(169);

        // Mostramos la película completa (esto llama a toString())
        System.out.println(pelicula);

        // Mostramos cada dato por separado con los getters
        System.out.println("Titulo:" + pelicula.getTitulo());
        System.out.println("Director" + pelicula.getDirector());
        System.out.println("Duración:" + pelicula.getDuracionMinutos());



    }
}
