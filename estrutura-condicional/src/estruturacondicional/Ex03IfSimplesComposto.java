package estruturacondicional;

import java.util.Scanner;

/**
 * Estrutura condicional simples e composta.
 *
 * Simples:                 Composta:
 *   if (condição) {          if (condição) {
 *       comandos                 comandos (se V)
 *   }                        }
 *                            else {
 *                                comandos (se F)
 *                            }
 *
 * Exemplo de entrada para testar: 7  (depois teste com 8)
 */
public class Ex03IfSimplesComposto {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int n = sc.nextInt();

        // ---------- if simples ----------
        // V: executa o bloco | F: pula o bloco
        if (n < 0) {
            System.out.println("O número é NEGATIVO");
        }

        // ---------- if / else (composta) ----------
        // V: executa só o bloco do if | F: executa só o bloco do else
        if (n % 2 == 0) {
            System.out.println("O número é PAR");
        }
        else {
            System.out.println("O número é ÍMPAR");
        }

        System.out.println("Fim do programa");
        sc.close();
    }
}
