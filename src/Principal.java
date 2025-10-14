import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Principal {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("MENU");
            System.out.println("1. Cadastrar loja");
            System.out.println("2. Cadastrar produto");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome da loja:");
                    String nome = scanner.nextLine();
                    System.out.println("Digite a quantidade de funcionários da loja");
                    int quantidadeDeFuncionarios = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Digite o salário base:");
                    double salarioBase = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Digite o nome da rua:");
                    String nomeDaRua = scanner.nextLine();
                    System.out.println("Digite o nome da cidade:");
                    String cidade = scanner.nextLine();
                    System.out.println("Digite o nome do estado:");
                    String estado = scanner.nextLine();
                    System.out.println("Digite o nome do pais:");
                    String pais = scanner.nextLine();
                    System.out.println("Digite o CEP:");
                    String cep = scanner.nextLine();
                    System.out.println("Digite o número:");
                    String numero = scanner.nextLine();
                    System.out.println("Digite o complemento:");
                    String complemento = scanner.nextLine();
                    System.out.println("Digite o dia:");
                    int dia = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Digite o mês:");
                    int mes = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Digite o ano:");
                    int ano = scanner.nextInt();
                    scanner.nextLine();

                    Endereco endereco = new Endereco(nomeDaRua, cidade, estado, pais, cep , numero, complemento);
                    Data data = new Data(dia, mes, ano);
                    Loja loja = new Loja(nome, quantidadeDeFuncionarios, salarioBase, endereco, data, 20);

                    break;

                case 2:
                    System.out.println("Digite o nome do produto:");
                    String nomeProduto = scanner.nextLine();
                    System.out.println("Digite o preço:");
                    double preco = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Digite o dia:");
                    int diaProduto = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Digite o mês:");
                    int mesProduto = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Digite o ano:");
                    int anoProduto = scanner.nextInt();
                    scanner.nextLine();

                    Data dataDeValidade = new Data(diaProduto, mesProduto, anoProduto);
                    Produto produto = new Produto(nomeProduto, preco, dataDeValidade);
                    boolean vencimento = produto.estaVencido(dataDeValidade);

                    System.out.println(vencimento);

                    break;
                case 3:

                    break;
                default:
                    System.out.println("Opção inválida");
            }

            System.out.println(); // linha em branco para separar
        } while (opcao != 3);

        scanner.close();
    }
}