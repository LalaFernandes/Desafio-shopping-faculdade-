public class Bijuteria extends Loja {
    private double metaVendas;

    public Bijuteria(String nome,
                     int quantidadeFuncionarios,
                     double salarioBase,
                     Endereco endereco,
                     Data data,
                     double metaVendas,
                     int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBase, endereco, data, quantidadeProdutos);
        this.metaVendas = metaVendas;
    }

    public double getMetaVendas() {
        return metaVendas;
    }

    public void setMetaVendas(double metaVendas) {
        this.metaVendas = metaVendas;
    }

    @Override
    public String toString() {
        return super.toString() + " e a meta de vendas é " + metaVendas;
    }
}
