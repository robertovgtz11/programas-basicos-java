import java.util.Scanner;

public class CalculoIMC {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa tu peso en kilogramos: ");
        double peso = entrada.nextDouble();

        System.out.print("Ingresa tu altura en metros: ");
        double altura = entrada.nextDouble();

        if (peso <= 0 || altura <= 0) {
            System.out.println("Error: el peso y la altura deben ser mayores que cero.");
        } else {
            double imc = peso / (altura * altura);
            System.out.printf("Tu indice de masa corporal (IMC) es: %.2f%n", imc);
        }

        entrada.close();
    }
}
