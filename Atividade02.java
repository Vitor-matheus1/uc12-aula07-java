/**
 * UC12 - Aula 07: Variáveis, Constantes e Tipos de Dados em Java
 * Atividade 2 - Loja Virtual
 * Aluno: Vitor Matheus Menezes de Araújo | Turma: 14330
 */
public class Atividade02 {
    public static void main(String[] args) {
        final String LOJA = "TechStore";
        final String MOEDA = "R$";

        String nomeProduto = "Notebook Dell Inspiron 15";
        double preco = 3899.90;
        int quantidadeEstoque = 15;
        boolean produtoAtivo = true;

        System.out.println("=== ATIVIDADE 2 - LOJA VIRTUAL (" + LOJA + ") ===");
        System.out.println("Produto: " + nomeProduto);
        System.out.println("Preço: " + MOEDA + " " + preco);
        System.out.println("Quantidade em estoque: " + quantidadeEstoque + " unidades");
        System.out.println("Produto ativo: " + produtoAtivo);
    }
}
