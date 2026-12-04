# Estrutura Condicional em Java

Exemplos do capítulo **Estrutura condicional** do curso *Java Completo* (Prof. Dr. Nelio Alves – educandoweb.com.br).

Cada classe tem seu próprio método `main` e pode ser executada separadamente.

## Conteúdo

| Arquivo | Tema |
|---|---|
| `Ex01ExpressoesComparativas` | Operadores `>` `<` `>=` `<=` `==` `!=` |
| `Ex02ExpressoesLogicas` | Operadores `&&` (E), `\|\|` (OU), `!` (NÃO) e tabelas verdade |
| `Ex03IfSimplesComposto` | `if` simples e `if / else` |
| `Ex04IfEncadeado` | Encadeamento com `else if` (Bom dia / Boa tarde / Boa noite) |
| `Ex05AtribuicaoCumulativa` | `+=` `-=` `*=` `/=` `%=` e o problema da operadora de telefonia |
| `Ex06SwitchCase` | Dia da semana com `if-else` e com `switch-case` |
| `Ex07Ternario` | Expressão condicional ternária `(condição) ? a : b` |
| `Ex08EscopoInicializacao` | Escopo de variáveis e inicialização obrigatória |
| `Ex09ExerciciosResolvidos` | Média, maior de três, intervalo e quadrante |

## Resumo da teoria

**Operadores comparativos:** `>` maior, `<` menor, `>=` maior ou igual, `<=` menor ou igual, `==` igual, `!=` diferente.

**Operadores lógicos:**

| A | B | A && B | A \|\| B | !A |
|---|---|---|---|---|
| F | F | F | F | V |
| F | V | F | V | V |
| V | F | F | V | F |
| V | V | V | V | F |

**Estrutura condicional:**

```java
if (condicao1) {
    // executa se condicao1 for verdadeira
}
else if (condicao2) {
    // executa se condicao2 for verdadeira
}
else {
    // executa se nenhuma for verdadeira
}
```

**Switch-case:**

```java
switch (x) {
    case 1:
        dia = "domingo";
        break;
    default:
        dia = "valor invalido";
        break;
}
```

**Ternário:**

```java
double desconto = (preco < 20.0) ? preco * 0.1 : preco * 0.05;
```

**Escopo:** uma variável declarada dentro de um bloco `{ }` só existe dentro dele, e uma variável não pode ser usada antes de receber um valor.

## Como executar

1. Abra a pasta do projeto no IntelliJ IDEA (**File → Open**).
2. Se pedir, configure o JDK (versão 17 ou mais recente).
3. Abra uma classe em `src/estruturacondicional` e clique no ▶ ao lado do `main`.
4. Nos programas que leem dados do teclado, digite no painel **Run**. O comentário no topo de cada classe traz um exemplo de entrada.
