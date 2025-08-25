import java.util.Date;

public class Transacao {

    private String tipo;
    private double valor;
    private Date data;
    private Conta conta;

    public Transacao(String tipo, double valor, Date data, Conta conta){
        this.tipo = tipo;
        this.valor = valor;
        this.data = data;
        this.conta = conta;
    }

    public void registrarTransacao(){
        System.out.println("Registrando transação de tipo: " + tipo + "no valor de R: " + valor);
    }

    public void exibirTransacao(){
        System.out.println("transação: " + tipo + "valor: R$" + valor + "Data: " + data);
    }
}
