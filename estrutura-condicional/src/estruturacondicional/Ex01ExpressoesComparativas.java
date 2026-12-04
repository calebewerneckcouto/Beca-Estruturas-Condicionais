package estruturacondicional;

/**
 * Expressões comparativas: o resultado é um valor verdade (true / false).
 *
 *   >   maior            <   menor
 *   >=  maior ou igual   <=  menor ou igual
 *   ==  igual            !=  diferente
 *
 * Atenção: = é ATRIBUIÇÃO, == é COMPARAÇÃO.
 */
public class Ex01ExpressoesComparativas {

    public static void main(String[] args) {

        int x = 5;

        System.out.println("Suponha x = " + x);
        System.out.println("5 > 10   -> " + (5 > 10));   // false
        System.out.println("x > 0    -> " + (x > 0));    // true
        System.out.println("x == 3   -> " + (x == 3));   // false
        System.out.println("10 <= 30 -> " + (10 <= 30)); // true
        System.out.println("x != 2   -> " + (x != 2));   // true
        System.out.println("x >= 5   -> " + (x >= 5));   // true
        System.out.println("x < 5    -> " + (x < 5));    // false

        // O resultado de uma comparação pode ser guardado numa variável boolean
        boolean maiorDeIdade = 20 >= 18;
        System.out.println("20 >= 18 guardado em boolean -> " + maiorDeIdade);

        // Strings NÃO devem ser comparadas com == ; use equals()
        String nome = "Maria";
        System.out.println("nome.equals(\"Maria\") -> " + nome.equals("Maria"));
    }
}
