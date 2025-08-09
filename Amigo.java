public class Amigo {
    String nombre;
    String apellido;
    String apodo;
    int edad;
    String estadoSentimental;

    public Amigo(String nombre, String apellido, String apodo, int edad, String estadoSentimental) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.apodo = apodo;
        this.edad = edad;
        this.estadoSentimental = estadoSentimental;
    }

    public String toString() {
        return nombre + " " + apellido + " (" + apodo + "), Edad: " + edad + ", Estado: " + estadoSentimental;
    }
}
