import java.util.Scanner;
import java.time.Year;

public class CalcularNacimiento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Obtener el año actual automáticamente
        int anioActual = Year.now().getValue();

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        // Calcular el año de nacimiento
        int anioNacimiento = anioActual - edad;

        System.out.println("Tu año de nacimiento es: " + anioNacimiento);
    }
}
