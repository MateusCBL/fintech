public class Conta {

    private String numeroConta;
    private String agencia;
    private double saldo;
    private Usuario usuario;


    public Conta(String numeroConta, String agencia, double saldo, Usuario usuario){
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldo;
        this.usuario = usuario;
    }

    public void consultarSaldo() {
        System.out.println("Saldo da conta" + numeroConta + ": R$" + saldo);
    }

    public void depositar(double valor) {
        System.out.println("Depositando R$" + valor + "na conta" + numeroConta);
    }

    public void sacar(double valor){
        System.out.println("Sacando R$" + valor + "na conta" +  numeroConta);
    }
}
