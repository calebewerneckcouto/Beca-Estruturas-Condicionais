package estruturacondicional;

import java.util.Scanner;

/**
 * Encadeamento de estruturas condicionais (mais de duas possibilidades).
 *
 *   horas < 12          -> Bom dia!
 *   12 <= horas < 18    -> Boa tarde!
 *   horas >= 18         -> Boa noite!
 *
 * Exemplo de entrada para testar: 9, 15 ou 20
 */
public class Ex04IfEncadeado {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas horas? ");
        int horas = sc.nextInt();

        // Forma 1: if dentro do else (encadeamento "aninhado")
        if (horas < 12) {
            System.out.println("Bom dia!");
        }
        else {
            if (horas < 18) {
                System.out.println("Boa tarde!");
            }
            else {
                System.out.println("Boa noite!");
            }
        }

        // Forma 2: else if (mais limpa e mais usada) — mesmo resultado
        if (horas < 12) {
            System.out.println("Bom dia! (else if)");
        }
        else if (horas < 18) {
            System.out.println("Boa tarde! (else if)");
        }
        else {
            System.out.println("Boa noite! (else if)");
        }

        sc.close();
    }
}
