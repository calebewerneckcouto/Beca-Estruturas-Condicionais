package estruturacondicional;

import java.util.Locale;
import java.util.Scanner;

/**
 * Exercícios resolvidos de estrutura condicional.
 *
 * Exemplo de entrada para testar:
 *   6.5 8.0
 *   7 15 3
 *   42.7
 *   -2.5 3.0
 */
public class Ex09ExerciciosResolvidos {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // 1) Aprovado / recuperação / reprovado pela média
        System.out.print("Duas notas: ");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double media = (n1 + n2) / 2.0;
        System.out.printf("Média = %.2f -> ", media);
        if (media >= 7.0) {
            System.out.println("APROVADO");
        }
        else if (media >= 5.0) {
            System.out.println("RECUPERAÇÃO");
        }
        else {
            System.out.println("REPROVADO");
        }
        System.out.println();

        // 2) Maior de três números
        System.out.print("Três números inteiros: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int maior;
        if (a >= b && a >= c) {
            maior = a;
        }
        else if (b >= c) {
            maior = b;
        }
        else {
            maior = c;
        }
        System.out.println("Maior = " + maior);
        System.out.println();

        // 3) Em qual intervalo está o número: [0,25] (25,50] (50,75] (75,100]
        System.out.print("Um número: ");
        double v = sc.nextDouble();
        if (v < 0.0 || v > 100.0) {
            System.out.println("Fora de intervalo");
        }
        else if (v <= 25.0) {
            System.out.println("Intervalo [0,25]");
        }
        else if (v <= 50.0) {
            System.out.println("Intervalo (25,50]");
        }
        else if (v <= 75.0) {
            System.out.println("Intervalo (50,75]");
        }
        else {
            System.out.println("Intervalo (75,100]");
        }
        System.out.println();

        // 4) Quadrante de um ponto (x, y)
        System.out.print("Coordenadas x e y: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        if (x == 0.0 && y == 0.0) {
            System.out.println("Origem");
        }
        else if (x == 0.0) {
            System.out.println("Eixo Y");
        }
        else if (y == 0.0) {
            System.out.println("Eixo X");
        }
        else if (x > 0.0 && y > 0.0) {
            System.out.println("Q1");
        }
        else if (x < 0.0 && y > 0.0) {
            System.out.println("Q2");
        }
        else if (x < 0.0 && y < 0.0) {
            System.out.println("Q3");
        }
        else {
            System.out.println("Q4");
        }

        sc.close();
    }
}
