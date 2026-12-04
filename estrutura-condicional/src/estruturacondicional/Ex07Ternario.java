package estruturacondicional;

/**
 * Expressão condicional ternária: alternativa ao if-else quando
 * se quer decidir um VALOR com base em uma condição.
 *
 *   (condição) ? valor_se_verdadeiro : valor_se_falso
 */
public class Ex07Ternario {

    public static void main(String[] args) {

        System.out.println("(2 > 4) ? 50 : 80               -> " + ((2 > 4) ? 50 : 80));                 // 80
        System.out.println("(10 != 3) ? \"Maria\" : \"Alex\" -> " + ((10 != 3) ? "Maria" : "Alex"));     // Maria

        double preco = 34.5;

        // Com if-else
        double desconto1;
        if (preco < 20.0) {
            desconto1 = preco * 0.1;
        }
        else {
            desconto1 = preco * 0.05;
        }

        // Com ternário (mesmo resultado, em uma linha)
        double desconto2 = (preco < 20.0) ? preco * 0.1 : preco * 0.05;

        System.out.printf("Desconto com if-else:  %.3f%n", desconto1);
        System.out.printf("Desconto com ternário: %.3f%n", desconto2);

        // Outro exemplo: maior de dois números
        int a = 12, b = 30;
        int maior = (a > b) ? a : b;
        System.out.println("Maior entre " + a + " e " + b + " = " + maior);

        // Ternário direto dentro de uma saída
        int idade = 16;
        System.out.println("Situação: " + (idade >= 18 ? "maior de idade" : "menor de idade"));
    }
}
