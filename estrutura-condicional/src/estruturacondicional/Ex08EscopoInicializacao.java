package estruturacondicional;

import java.util.Locale;
import java.util.Scanner;

/**
 * Escopo e inicialização.
 *
 * - Escopo: região do programa onde a variável é válida (pode ser usada).
 *   Uma variável declarada dentro de um bloco { } só existe dentro dele.
 * - Uma variável não pode ser usada se não foi iniciada.
 *
 * Exemplo de entrada para testar: 150  (depois teste com 80)
 */
public class Ex08EscopoInicializacao {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Preço: ");
        double price = sc.nextDouble();

        // ---------- ERRADO (não compila) ----------
        // if (price > 100.0) {
        //     double discount = price * 0.1;   // discount só existe dentro deste bloco
        // }
        // System.out.println(discount);        // ERRO: discount está fora do escopo

        // ---------- TAMBÉM ERRADO (não compila) ----------
        // double discount;
        // if (price > 100.0) {
        //     discount = price * 0.1;
        // }
        // System.out.println(discount);        // ERRO: pode não ter sido iniciada

        // ---------- CORRETO ----------
        double discount;                         // declarada FORA do if
        if (price > 100.0) {
            discount = price * 0.1;
        }
        else {
            discount = 0.0;                      // garante que sempre terá valor
        }
        System.out.printf("Desconto: %.2f%n", discount);

        sc.close();
    }
}
