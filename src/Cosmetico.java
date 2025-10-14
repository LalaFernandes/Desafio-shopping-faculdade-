public class Cosmetico extends Loja {
    private double taxaComercializacao;

    public Cosmetico(String nome,
                     int quantidadeFuncionarios,
                     double salarioBase,
                     Endereco endereco,
                     Data data,
                     double taxaComercializacao,
                     int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBase, endereco, data, quantidadeProdutos);
        this.taxaComercializacao = taxaComercializacao;
    }

    public double getTaxaComercializacao() {
        return taxaComercializacao;
    }

    public void setTaxaComercializacao(double taxaComercializacao) {
        this.taxaComercializacao = taxaComercializacao;
    }

    @Override
    public String toString() {
        return super.toString() + " e a taxa de comercialização é " + taxaComercializacao;
    }
}
