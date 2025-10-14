public class Produto {
    private String nome;
    private double preco;
    private Data dataValidade;

    public Produto(String nome, double preco, Data dataDeValidade) {
        this.nome = nome;
        this.preco = preco;
        this.dataValidade = dataDeValidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Data getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(Data dataDeValidade) {
        this.dataValidade = dataDeValidade;
    }

    @Override
    public String toString() {
        return "O nome do produto é " + nome + ", o preço é " + preco + " e a data de validade é " + dataValidade;
    }

    public boolean estaVencido(Data data) {
        if (data.getAno() > this.dataValidade.getAno()) return true;
        if (data.getAno() == this.dataValidade.getAno() &&
                data.getMes() > this.dataValidade.getMes()){
            return true;
        }
        if (data.getAno() == this.dataValidade.getAno() &&
                data.getMes() == this.dataValidade.getMes() &&
                data.getDia() > this.dataValidade.getDia()) {
            return true;
        }

        return false;
    }
}
