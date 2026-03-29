import classes.Biblioteca;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcao;

        do {
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Buscar livro por nome");
            System.out.println("0 - Sair");
            System.out.println("Escolha a opção digitando o número: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("Nome do livro: ");
                    String nome = scanner.nextLine();
                    System.out.println("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.println("Ano de Lançamento: ");
                    int anoLancamento = scanner.nextInt();
                    biblioteca.adicionarLivro(nome, autor, anoLancamento);
                    System.out.println("Livro adicionado!");
                    break;
                case 2:
                    biblioteca.listarLivros();
                    break;
                case 3:
                    System.out.println("Digite o nome do livro para buscar");
                    String busca = scanner.nextLine();
                    biblioteca.buscaTitulo(busca);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while( opcao != 0);
        }
    }
