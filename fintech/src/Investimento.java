public class Investimento {

    private String tipoInvestimento;
    private double valorAplicado;
    private double rendimentoAnual;


    public Investimento(String tipoInvestimento, double valorAplicado, double rendimentoAnual) {
    this.tipoInvestimento =tipoInvestimento;
    this.valorAplicado =valorAplicado;
    this.rendimentoAnual =rendimentoAnual;
   }

   public void aplicarInvestimento(){
        System.out.println("aplicando em " + tipoInvestimento + " o valor de R$" + valorAplicado);
   }

   public void calcularRendimento(){
        System.out.println("Calulando rendimento de investimento:" + tipoInvestimento);
   }

}
