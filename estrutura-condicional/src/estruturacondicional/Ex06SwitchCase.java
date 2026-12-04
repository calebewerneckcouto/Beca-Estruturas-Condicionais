package estruturacondicional;

import java.util.Scanner;

/**
 * Estrutura switch-case: alternativa a vários if-else encadeados
 * quando o fluxo depende do VALOR de uma variável.
 *
 *   switch (expressão) {
 *       case valor1:
 *           comandos
 *           break;      // sem o break, a execução "cai" no próximo case
 *       default:
 *           comandos    // quando nenhum case bate
 *           break;
 *   }
 *
 * Problema: ler um inteiro de 1 a 7 (1 = domingo) e mostrar o dia da semana.
 * Exemplos: 1 -> domingo | 4 -> quarta | 9 -> valor invalido
 */
public class Ex06SwitchCase {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número de 1 a 7: ");
        int x = sc.nextInt();

        // ---------- Versão com if-else encadeado ----------
        String diaIf;
        if (x == 1) {
            diaIf = "domingo";
        }
        else if (x == 2) {
            diaIf = "segunda";
        }
        else if (x == 3) {
            diaIf = "terca";
        }
        else if (x == 4) {
            diaIf = "quarta";
        }
        else if (x == 5) {
            diaIf = "quinta";
        }
        else if (x == 6) {
            diaIf = "sexta";
        }
        else if (x == 7) {
            diaIf = "sabado";
        }
        else {
            diaIf = "valor invalido";
        }
        System.out.println("Dia da semana (if-else): " + diaIf);

        // ---------- Mesma lógica com switch-case ----------
        String dia;
        switch (x) {
            case 1:
                dia = "domingo";
                break;
            case 2:
                dia = "segunda";
                break;
            case 3:
                dia = "terca";
                break;
            case 4:
                dia = "quarta";
                break;
            case 5:
                dia = "quinta";
                break;
            case 6:
                dia = "sexta";
                break;
            case 7:
                dia = "sabado";
                break;
            default:
                dia = "valor invalido";
                break;
        }
        System.out.println("Dia da semana (switch): " + dia);

        // ---------- Vários cases para o mesmo bloco ----------
        switch (x) {
            case 1:
            case 7:
                System.out.println("É fim de semana!");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("É dia útil.");
                break;
            default:
                System.out.println("Dia inexistente.");
                break;
        }

        sc.close();
    }
}
