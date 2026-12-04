package estruturacondicional;

/**
 * Expressões lógicas: combinam valores verdade.
 *
 *   &&  E    -> todas as condições devem ser verdadeiras
 *   ||  OU   -> pelo menos uma condição deve ser verdadeira
 *   !   NÃO  -> inverte a condição
 */
public class Ex02ExpressoesLogicas {

    public static void main(String[] args) {

        int x = 5;
        System.out.println("Suponha x = " + x);

        System.out.println();
        System.out.println("=== Operador E (&&) ===");
        System.out.println("x > 0 && x != 3              -> " + (x > 0 && x != 3));               // true
        System.out.println("x <= 20 && x == 10           -> " + (x <= 20 && x == 10));            // false
        System.out.println("x <= 20 && x == 10 && x != 3 -> " + (x <= 20 && x == 10 && x != 3));  // false

        System.out.println();
        System.out.println("=== Operador OU (||) ===");
        System.out.println("x > 0 || x != 3              -> " + (x > 0 || x != 3));               // true
        System.out.println("x == 10 || x <= 20           -> " + (x == 10 || x <= 20));            // true
        System.out.println("x <= 0 || x != 3 || x != 5   -> " + (x <= 0 || x != 3 || x != 5));    // true

        System.out.println();
        System.out.println("=== Operador NÃO (!) ===");
        System.out.println("!(x == 10)                   -> " + !(x == 10));                      // true
        System.out.println("!(x >= 2)                    -> " + !(x >= 2));                       // false
        System.out.println("!(x <= 20 && x == 10)        -> " + !(x <= 20 && x == 10));           // true

        System.out.println();
        System.out.println("=== Tabelas verdade ===");
        boolean f = false, v = true;
        System.out.println("A      B      | A && B | A || B");
        System.out.printf("%-6s %-6s | %-6s | %-6s%n", f, f, f && f, f || f);
        System.out.printf("%-6s %-6s | %-6s | %-6s%n", f, v, f && v, f || v);
        System.out.printf("%-6s %-6s | %-6s | %-6s%n", v, f, v && f, v || f);
        System.out.printf("%-6s %-6s | %-6s | %-6s%n", v, v, v && v, v || v);
        System.out.println();
        System.out.println("A      | !A");
        System.out.printf("%-6s | %-6s%n", f, !f);
        System.out.printf("%-6s | %-6s%n", v, !v);

        System.out.println();
        System.out.println("=== Exemplos do dia a dia ===");
        // E: habilitação exige passar em TODOS os exames
        boolean psicotecnico = true, legislacao = true, direcao = false;
        System.out.println("Pode tirar habilitação? " + (psicotecnico && legislacao && direcao));

        // OU: vaga especial se for idoso OU pessoa com deficiência OU gestante
        boolean idoso = false, pcd = false, gestante = true;
        System.out.println("Pode usar a vaga especial? " + (idoso || pcd || gestante));

        // NÃO: bolsa se NÃO tiver renda maior que 3000
        double rendaJoao = 5000.0, rendaJose = 2000.0;
        System.out.println("João tem direito à bolsa? " + !(rendaJoao > 3000.0));
        System.out.println("José tem direito à bolsa? " + !(rendaJose > 3000.0));
    }
}
