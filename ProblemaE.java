package ATT_02;

import java.util.Scanner;
import java.util.Locale;

public class ProblemaE {
    public static void main(String[] args) {
        // Usamos Locale.US para aceitar pontos em vez de vírgulas nos números decimais
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        while (true) {
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double theta = sc.nextDouble();

            // Condição de parada: se todos forem zero
            if (a == 0 && b == 0 && theta == 0) {
                break;
            }

            // Converter graus para radianos
            double radianos = theta * (Math.PI / 180.0);
            
            // Calcular a área
            double area = 0.5 * a * b * Math.sin(radianos);

            // Imprimir com 4 casas decimais
            System.out.printf(Locale.US, "%.4f\n", area);
        }
        sc.close();
    }
}