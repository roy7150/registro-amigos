import java.util.ArrayList;
import java.util.Scanner;

public class RegistroAmigos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Amigo> listaAmigos = new ArrayList<>();

        String respuesta = "si";

        while (respuesta.equals("si")) {
            System.out.println("Escriba nombre del amigo:");
            String nombre = sc.nextLine();

            System.out.println("Escriba apellido del amigo:");
            String apellido = sc.nextLine();

            System.out.println("Escriba apodo del amigo:");
            String apodo = sc.nextLine();

            System.out.println("Escriba edad del amigo:");
            int edad = Integer.parseInt(sc.nextLine());

            System.out.println("Escriba estado sentimental del amigo (soltero, casado, amante, etc.):");
            String estado = sc.nextLine();

            Amigo nuevoAmigo = new Amigo(nombre, apellido, apodo, edad, estado);
            listaAmigos.add(nuevoAmigo);

            System.out.println("¿Desea registrar otro amigo? (si/no)");
            respuesta = sc.nextLine();
        }

        System.out.println("\nLista de todos los amigos registrados:");
        for (Amigo a : listaAmigos) {
            System.out.println(a);
        }

        System.out.println("\nLista de amigos solteros:");
        for (Amigo a : listaAmigos) {
            if (a.estadoSentimental.equals("soltero")) {
                System.out.println(a);
            }
        }

        sc.close();
    }
}
