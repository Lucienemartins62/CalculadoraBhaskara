import java.util.Scanner;

public class Bhaskara {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. PEGA OS VALORES
        System.out.print("Digite o valor de A: ");
        double a = scanner.nextDouble();

        System.out.print("Digite o valor de B: ");
        double b = scanner.nextDouble();

        System.out.print("Digite o valor de C: ");
        double c = scanner.nextDouble();

        if (a == 0) {
            System.out.println("Erro: A não pode ser 0. Não é equação de 2º grau.");
            scanner.close();
            return;
        }

        // 2. CALCULA O DELTA
        double delta = Math.pow(b, 2) - 4 * a * c; // Math.pow(b, 2) = b² "b dois pequenininho em cima"

        System.out.println("\nDelta = " + delta);

        // 3. VERIFICA OS 3 CASOS
        if (delta > 0) {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("A equação tem DUAS raízes reais:");
            System.out.printf("X1 = %.2f\n", x1);
            System.out.printf("X2 = %.2f\n", x2);
            
        } else if (delta == 0) {
            double x = -b / (2 * a);
            System.out.println("A equação tem UMA raiz real:");
            System.out.printf("X = %.2f\n", x);
            
        } else {
            System.out.println("A equação NÃO tem raiz real.");
        }

        scanner.close();
    }
}