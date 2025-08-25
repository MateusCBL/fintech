public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("nome", "emailrandomico", "12356" , 25);
        usuario.cadastrarUsuario();

        Conta conta = new Conta("122334-6", "0111", 1000.0, usuario);
        conta.consultarSaldo();
        conta.depositar(500.0);
        conta.sacar(372);

        Transacao transacao = new Transacao("Deposito", 500.0, new java.util.Date(), conta);
        transacao.registrarTransacao();

        Investimento investimento = new Investimento("Tesouro Direto", 1000.0, 0.00);
        investimento.aplicarInvestimento();
        investimento.calcularRendimento();
    }
}