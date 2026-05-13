import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Loja loja = null;
            Produto produto = null;
            
            while (true) {
                System.out.println("\n(1) criar uma loja");
                System.out.println("(2) criar um produto");
                System.out.println("(3) sair");
                System.out.print("Escolha uma opçao: ");
                int opcao = scanner.nextInt();
                scanner.nextLine();
                
                if (opcao == 1) {
                    System.out.print("Nome da loja: ");
                    String nome = scanner.nextLine();
                    System.out.print("Quantidade de funcionários: ");
                    int qntFunc = scanner.nextInt();
                    System.out.print("Salário base (-1 se nao quiser definir): ");
                    double salario = scanner.nextDouble();
                    scanner.nextLine();
                    
                    System.out.println("Endereço:");
                    System.out.print("Rua: "); String rua = scanner.nextLine();
                    System.out.print("Cidade: "); String cidade = scanner.nextLine();
                    System.out.print("Estado: "); String estado = scanner.nextLine();
                    System.out.print("País: "); String pais = scanner.nextLine();
                    System.out.print("CEP: "); String cep = scanner.nextLine();
                    System.out.print("Número: "); String numero = scanner.nextLine();
                    System.out.print("Complemento: "); String complemento = scanner.nextLine();
                    Endereco endereco = new Endereco(rua, cidade, estado, pais, cep, numero, complemento);
                    
                    System.out.println("Data de fundaçao:");
                    System.out.print("Dia: "); int dia = scanner.nextInt();
                    System.out.print("Mês: "); int mes = scanner.nextInt();
                    System.out.print("Ano: "); int ano = scanner.nextInt();
                    Data data = new Data(dia, mes, ano);
                    
                    if (salario == -1) loja = new Loja(nome, qntFunc, endereco, data);
                    else loja = new Loja(nome, qntFunc, salario, endereco, data);
                    
                    System.out.println("Loja criada: " + loja);
                    
                } else if (opcao == 2) {
                    System.out.print("Nome do produto: ");
                    String nome = scanner.nextLine();
                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();
                    System.out.println("Data de validade:");
                    System.out.print("Dia: "); int dia = scanner.nextInt();
                    System.out.print("Mês: "); int mes = scanner.nextInt();
                    System.out.print("Ano: "); int ano = scanner.nextInt();
                    scanner.nextLine();
                    Data validade = new Data(dia, mes, ano);
                    produto = new Produto(nome, preco, validade);
                    System.out.println("Produto criado: " + produto);
                } else if (opcao == 3) {
                    break;
                } else {
                    System.out.println("Opçao inválida");
                }
            }
            
            if (loja != null && produto != null) {
                Data ref = new Data(20, 10, 2023);
                if (produto.estaVencido(ref)) {
                    System.out.println("\nPRODUTO VENCIDO");
                } else {
                    System.out.println("\nPRODUTO NAO VENCIDO");
                }
                System.out.println(loja);
            }
        }
    }
}

