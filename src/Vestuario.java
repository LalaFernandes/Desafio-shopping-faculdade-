public class Vestuario extends Loja {
    private boolean produtosImportados;

    public Vestuario(String nome,
                              int quantidadeFuncionarios,
                              double salarioBase,
                              Endereco endereco,
                              Data data,
                              boolean produtosImportados,
                     int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBase, endereco, data, quantidadeProdutos);
        this.produtosImportados = produtosImportados;
    }

    public boolean getProdutosImportados() {
        return produtosImportados;
    }

    public void setProdutosImportados(boolean produtosImportados) {
        this.produtosImportados = produtosImportados;
    }

    @Override
    public String toString() {
        return super.toString() + ". A loja tem produtos importados no momento?" + produtosImportados;
    }
}
