package estruturacondicional;

import java.util.Locale;
import java.util.Scanner;

/**
 * Operadores de atribuição cumulativa:
 *
 *   a += b;   ->  a = a + b;
 *   a -= b;   ->  a = a - b;
 *   a *= b;   ->  a = a * b;
 *   a /= b;   ->  a = a / b;
 *   a %= b;   ->  a = a % b;
 *
 * Problema: plano de telefonia custa R$ 50.00 com 100 minutos.
 * Cada minuto excedente custa R$ 2.00.
 *
 * Exemplos:  22 -> R$ 50.00   |   103 -> R$ 56.00
 */
public class Ex05AtribuicaoCumulativa {

    public static void main(String[] args) {

        // Demonstração dos operadores
        int a = 10;
        a += 5;  System.out.println("a += 5  -> " + a); // 15
        a -= 3;  System.out.println("a -= 3  -> " + a); // 12
        a *= 2;  System.out.println("a *= 2  -> " + a); // 24
        a /= 4;  System.out.println("a /= 4  -> " + a); // 6
        a %= 4;  System.out.println("a %= 4  -> " + a); // 2
        System.out.println();

        // Problema da operadora de telefonia
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Minutos consumidos: ");
        int minutos = sc.nextInt();

        double conta = 50.0;
        if (minutos > 100) {
            conta += (minutos - 100) * 2.0;   // mesmo que: conta = conta + (minutos - 100) * 2.0;
        }

        System.out.printf("Valor a pagar: R$ %.2f%n", conta);
        sc.close();
    }
}
