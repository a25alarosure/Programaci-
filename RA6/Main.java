import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        // Bucle que se repite hasta que se ingrese un número válido
        while (true) {
            System.out.print("Introduce un número: ");
            
            // Verificamos si la siguiente entrada es un número entero
            if (scanner.hasNextInt()) {
                // Si es un número, lo leemos y salimos del bucle
                numero = scanner.nextInt();
                break;
            } else {
                // Si no es un número, mostramos el mensaje de error
                System.out.println("No has introducido un número válido. Intenta de nuevo.");
                // Limpiamos el buffer para evitar que el programa se quede esperando
                scanner.nextLine();
            }
        }

        // Al salir del bucle, mostramos el número ingresado
        System.out.println("Has introducido el número: " + numero);
    }
}
