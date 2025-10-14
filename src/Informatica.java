public class Informatica extends Loja {
    private double seguroEletronicos;

    public Informatica(String nome,
                       int quantidadeFuncionarios,
                       double salarioBase,
                       Endereco endereco,
                       Data data,
                       double seguroEletronicos,
                       int quantidadeProdutos) {
        super(nome, quantidadeFuncionarios, salarioBase, endereco, data, quantidadeProdutos);
        this.seguroEletronicos = seguroEletronicos;
    }

    public double getSeguroEletronicos() {
        return seguroEletronicos;
    }

    public void setSeguroEletronicos(double seguroEletronicos) {
        this.seguroEletronicos = seguroEletronicos;
    }

    @Override
    public String toString() {
        return super.toString() + " e o valor do seguro mensal é" + seguroEletronicos;
    }
}