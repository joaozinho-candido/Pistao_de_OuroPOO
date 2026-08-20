public class MainOficina {

    public static void main(String[] args) {

        Estoque estoque = new Estoque();

        // Dar entrada de 5 unidades
        estoque.darEntrada("VELA-NGK", 5);

        // Dar entrada de mais 5 unidades
        estoque.darEntrada("VELA-NGK", 5);

        // Baixa de 3 unidades
        boolean baixa1 = estoque.darBaixa("VELA-NGK", 3);
        System.out.println("Baixa de 3 unidades realizada: " + baixa1);

        // Tentativa de baixa de 20 unidades
        boolean baixa2 = estoque.darBaixa("VELA-NGK", 20);
        System.out.println("Baixa de 20 unidades realizada: " + baixa2);

        // Saldo final
        int saldoFinal = estoque.consultarQuantidade("VELA-NGK");
        System.out.println("Saldo final: " + saldoFinal + " unidades");
    }
}