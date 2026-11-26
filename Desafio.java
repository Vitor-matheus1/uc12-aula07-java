/**
 * UC12 - Aula 07: Variáveis, Constantes e Tipos de Dados em Java
 * Desafio da Aula - Sistema de Cadastro de Clientes (TechStore)
 * Aluno: Vitor Matheus Menezes de Araújo | Turma: 14330
 */
public class Desafio {
    public static void main(String[] args) {
        final String EMPRESA = "TechStore";
        final String MODULO = "Cadastro de Clientes";

        String nome = "Ana Paula Souza";
        String cpf = "123.456.789-01";
        int idade = 28;
        double limiteCredito = 4500.00;
        boolean clienteAtivo = true;

        System.out.println("==========================================");
        System.out.println("  " + EMPRESA.toUpperCase() + " - " + MODULO.toUpperCase());
        System.out.println("==========================================");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Limite de crédito: R$ " + limiteCredito);
        System.out.println("Cliente ativo: " + clienteAtivo);
        System.out.println("==========================================");
    }
}
