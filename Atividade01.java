/**
 * UC12 - Aula 07: Variáveis, Constantes e Tipos de Dados em Java
 * Atividade 1 - Cadastro Básico
 * Aluno: Vitor Matheus Menezes de Araújo | Turma: 14330
 */
public class Atividade01 {
    public static void main(String[] args) {
        final String PAIS = "Brasil";

        String nome = "Vitor Matheus Menezes de Araújo";
        String cidade = "Porto Alegre";
        String telefone = "(51) 000000-0000";
        int idade = 22;

        System.out.println("=== ATIVIDADE 1 - CADASTRO BÁSICO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Cidade: " + cidade + " - " + PAIS);
        System.out.println("Telefone: " + telefone);
        System.out.println("Idade: " + idade + " anos");
    }
}
