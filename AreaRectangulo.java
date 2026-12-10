import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa la base del rectangulo: ");
        double base = entrada.nextDouble();

        System.out.print("Ingresa la altura del rectangulo: ");
        double altura = entrada.nextDouble();

        double area = base * altura;
        System.out.printf("El area del rectangulo es: %.2f unidades cuadradas%n", area);

        entrada.close();
    }
}
