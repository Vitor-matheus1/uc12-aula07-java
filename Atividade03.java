/**
 * UC12 - Aula 07: Variáveis, Constantes e Tipos de Dados em Java
 * Atividade 3 - Análise de Tipos (Demonstração Prática)
 * Aluno: Vitor Matheus Menezes de Araújo | Turma: 14330
 */
public class Atividade03 {
    public static void main(String[] args) {
        String cpf = "123.456.789-00";
        int quantidadeProdutos = 3;
        double valorPedido = 1450.75;
        boolean situacaoPedido = true;
        char inicialCliente = 'V';

        System.out.println("=== ATIVIDADE 3 - ANÁLISE DE TIPOS ===");
        System.out.println("CPF (String): " + cpf);
        System.out.println("Quantidade de produtos (int): " + quantidadeProdutos);
        System.out.println("Valor do pedido (double): R$ " + valorPedido);
        System.out.println("Situação do pedido ativo/pago (boolean): " + situacaoPedido);
        System.out.println("Inicial do cliente (char): " + inicialCliente);
    }
}
