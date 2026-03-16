package util;

/**
 * Classe utilitária para validação de dados de entrada.
 * Contém métodos estáticos para validar nome, idade e nota,
 * além de retornar mensagens de erro apropriadas.
 */
public class Validacoes {

    private Validacoes() {
        // Evita instância
    }

    public static boolean nomeValido(String nome) {
        return !(nome == null || nome.trim().isEmpty() || nome.matches(".*\\d+.*"));
    }

    public static String mensagemErroNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: O nome não pode estar vazio!";
        } else if (nome.matches(".*\\d+.*")) {
            return "Erro: O nome não pode conter números!";
        }
        return "";
    }

    public static boolean idadeValida(int idade) {
        return idade >= 0 && idade <= 150;
    }

    public static String mensagemErroIdade(int idade) {
        if (idade < 0) {
            return "Erro: A idade não pode ser negativa!";
        } else if (idade > 150) {
            return "Erro: Idade inválida!";
        }
        return "";
    }

    public static boolean notaValida(float nota) {
        return nota >= 0 && nota <= 10;
    }

    public static String mensagemErroNota(float nota) {
        if (nota < 0) {
            return "Erro: Nota muito baixa!";
        } else if (nota > 10) {
            return "Erro: Nota inválida!";
        }
        return "";
    }
}