public class Alimentacao extends Loja {
    private Data dataAlvara;

    public Alimentacao(String nome,
                       int quantidadeFuncionarios,
                       double salarioBase,
                       Endereco endereco,
                       Data data,
                       Data dataAlvara,
                       int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBase, endereco, data, quantidadeProdutos);
        this.dataAlvara = dataAlvara;
    }

    public Data getDataAlvara() {
        return dataAlvara;
    }

    public void setDataAlvara(Data dataAlvara) {
        this.dataAlvara = dataAlvara;
    }

    @Override
    public String toString() {
        return super.toString() + " e a data do alvará é " + dataAlvara;
    }
}
