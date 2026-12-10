import java.util.Scanner;

public class SalarioNeto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa el salario bruto mensual: $");
        double salarioBruto = entrada.nextDouble();

        System.out.print("Ingresa el porcentaje de impuestos: ");
        double porcentajeImpuestos = entrada.nextDouble();

        System.out.print("Ingresa las deducciones adicionales: $");
        double deducciones = entrada.nextDouble();

        if (salarioBruto < 0 || porcentajeImpuestos < 0 || porcentajeImpuestos > 100 || deducciones < 0) {
            System.out.println("Error: verifica que los valores sean validos y el impuesto este entre 0 y 100.");
        } else {
            double impuesto = salarioBruto * (porcentajeImpuestos / 100.0);
            double salarioNeto = salarioBruto - impuesto - deducciones;

            System.out.printf("Impuesto retenido: $%.2f%n", impuesto);
            System.out.printf("Salario neto: $%.2f%n", salarioNeto);
        }

        entrada.close();
    }
}
