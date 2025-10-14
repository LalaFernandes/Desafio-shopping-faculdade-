import java.util.Arrays;
import java.util.Objects;

public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int quantidadeLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[quantidadeLojas];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Loja[] getLojas() {
        return lojas;
    }

    public void setLojas(Loja[] lojas) {
        this.lojas = lojas;
    }

    @Override
    public String toString() {
        return "O nome do Shopping é " + nome + ", o endereço é " +
                endereco + " e as lojas são " + Arrays.toString(lojas);
    }

    public boolean insereLoja(Loja loja) {
        for (int i = 0; i < this.lojas.length; i++) {
            if (this.lojas[i] == null) {
                this.lojas[i] = loja;
                return true;
            }
        }
        return false;
    }

    public boolean removeLoja(String nome) {
        for (int i = 0; i < this.lojas.length; i++) {
            if (this.lojas[i] != null && Objects.equals(this.lojas[i].getNome(), nome)) {
                this.lojas[i] = null;
                return true;
            }
        }
        return false;
    }

    public int quantidadeLojasPorTipo(String tipo) {
        int contador = 0;

        switch (tipo) {
            case "Cosmetico":
            case "Vestuario":
            case "Bijuteria":
            case "Alimentacao":
            case "Informatica":
                break;
            default:
                return -1;
        }

        for (Loja loja : lojas) {
            if (loja != null && loja.getClass().getSimpleName().equalsIgnoreCase(tipo)) {
                contador++;
            }
        }

        return contador;
    }

    public Informatica lojaSeguroMaisCaro() {
        Informatica lojaMaisCara = null;

        for (Loja loja : lojas) {
            if (loja instanceof Informatica inf) {
                if (lojaMaisCara == null || inf.getSeguroEletronicos() > lojaMaisCara.getSeguroEletronicos()) {
                    lojaMaisCara = inf;
                }
            }
        }

        return lojaMaisCara;
    }

}
