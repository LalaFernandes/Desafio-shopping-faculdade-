import java.util.Arrays;
import java.util.Objects;

public class Loja {
    private String nome;
    private int quantidadeFuncionarios;
    private double salarioBase;
    private Endereco endereco;
    private Data dataFundacao;
    private Produto[] estoqueProdutos;

    public Loja(String nome, int quantidadeFuncionarios, double salarioBase, Endereco endereco, Data data,
                int quantidadeProdutos) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBase = salarioBase;
        this.endereco = endereco;
        this.dataFundacao = data;
        this.estoqueProdutos = new Produto[quantidadeProdutos];
    }

    public Loja(String nome, int quantidadeFuncionarios, Endereco endereco, Data data, int quantidadeProdutos) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBase = -1;
        this.endereco = endereco;
        this.dataFundacao = data;
        this.estoqueProdutos = new Produto[quantidadeProdutos];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantidadeFuncionarios() {
        return quantidadeFuncionarios;
    }

    public void setQuantidadeFuncionarios(int quantidadeFuncionarios) {
        this.quantidadeFuncionarios = quantidadeFuncionarios;
    }

    public double getSalarioBaseFuncionario() {
        return salarioBase;
    }

    public void setSalarioBaseFuncionario(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Data getDataFundacao() {
        return dataFundacao;
    }

    public void setDataFundacao(Data data) {
        this.dataFundacao = data;
    }

    public Produto[] getEstoqueProdutos() {
        return estoqueProdutos;
    }

    public void setEstoqueProdutos(Produto[] estoqueProdutos) {
        this.estoqueProdutos = estoqueProdutos;
    }

    @Override
    public String toString() {
        return "O nome da Loja é " + nome + " tem " +
                quantidadeFuncionarios + " funcionários, o salário base é " +
                salarioBase + " o endereço é " + endereco + ", a data de fundação é " + dataFundacao +
                " e o estoque de produtos é " + Arrays.toString(estoqueProdutos);
    }

    public double gastosComSalario() {
        if (this.salarioBase == -1) {
            return -1;
        }

        return this.quantidadeFuncionarios * this.salarioBase;

    }

    public char tamanhoDaLoja() {
        if (this.quantidadeFuncionarios < 10) {
            return 'P';
        }

        if (this.quantidadeFuncionarios <= 30) {
            return 'M';
        }

        return 'G';

    }

    public Produto[] imprimeProdutos() {
        return estoqueProdutos;
    }

    public boolean insereProduto(Produto produto) {
        for (int i = 0; i < this.estoqueProdutos.length; i++) {
            if (this.estoqueProdutos[i] == null) {
                this.estoqueProdutos[i] = produto;
                return true;
            }
        }
        return false;
    }

    public boolean removeProduto(String nome) {
        for (int i = 0; i < this.estoqueProdutos.length; i++) {
            if (this.estoqueProdutos[i] != null && Objects.equals(this.estoqueProdutos[i].getNome(), nome)) {
                this.estoqueProdutos[i] = null;
                return true;
            }
        }
        return false;
    }
}
