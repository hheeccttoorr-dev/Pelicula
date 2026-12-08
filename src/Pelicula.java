// Clase Pelicula con atributos privados y validaciones en los setters
public class Pelicula {
    // Atributos privados: solo se pueden usar desde dentro de la clase
    private String titulo;
    private String director;
    private int duracionMinutos;

    // Constructor: recibe los tres datos y los guarda en los atributos
    public Pelicula(String titulo, String director, int duracionMinutos) {
        this.titulo = titulo;
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    // Muestra los datos de la película por pantalla usando toString()
    public void mostrarInformacion(){
        System.out.println(toString());
    }

    // Getter y setter del título: el setter lanza una excepción si es nulo o está vacío
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo==null||titulo.trim().isEmpty()){
            throw new IllegalArgumentException("El titulo no puede estar vacio o nulo");
        }
        this.titulo = titulo;
    }

    // Getter y setter del director: el setter lanza una excepción si es nulo o está vacío
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if(director==null||director.trim().isEmpty()){
            throw new IllegalArgumentException("El director no puede estar vacio o nulo");
        }
        this.director = director;
    }

    // Getter y setter de la duración: el setter solo admite valores mayores que 0
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos<=0){
            throw new IllegalArgumentException("Tiene que ser mayor que cero");
        }
        this.duracionMinutos = duracionMinutos;
    }

    // toString(): devuelve los datos de la película en forma de texto
    @Override
    public String toString() {
        return "Pelicula{"+
                "titulo="+titulo+"\""+
                ", director='"+director+'\''+
                ", duracionMinutos="+duracionMinutos+
                '}';
    }
}
