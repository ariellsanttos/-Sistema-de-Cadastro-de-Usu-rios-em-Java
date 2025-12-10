// Classe Main.java
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorUsuarios gerenciador = new GerenciadorUsuarios();

        int opcao = 0;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Fazer Login");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                System.out.println("Opção inválida. Tente novamente.");
                scanner.next(); // Consome a entrada inválida
                continue;
            }
            scanner.nextLine(); // Limpa o buffer do teclado

            // Lógica do menu
            switch (opcao) {
                case 1:
                    realizarCadastro(scanner, gerenciador);
                    break;
                case 2:
                    realizarLogin(scanner, gerenciador);
                    break;
                case 3:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção desconhecida.");
            }
        } while (opcao != 3);

        scanner.close();
    }

    // Método para tratar o Cadastro
    private static void realizarCadastro(Scanner scanner, GerenciadorUsuarios gerenciador) {
        System.out.println("\n--- NOVO CADASTRO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("CPF (apenas números): ");
        String cpf = scanner.nextLine();
        System.out.print("Senha: ");
        char[] senha = scanner.nextLine().toCharArray();

        if (gerenciador.cadastrar(nome, email, cpf, senha)) {
            System.out.println("✅ Cadastro realizado com sucesso!");
        } else {
            System.out.println("❌ Falha no cadastro.");
        }

        // Limpar a senha digitada após o uso
        Arrays.fill(senha, ' ');
    }

    // Método para tratar o Login
    private static void realizarLogin(Scanner scanner, GerenciadorUsuarios gerenciador) {
        System.out.println("\n--- LOGIN ---");
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Senha: ");
        char[] senha = scanner.nextLine().toCharArray();

        Usuario usuarioLogado = gerenciador.login(cpf, senha);

        if (usuarioLogado != null) {
            System.out.println("\n✅ Login bem-sucedido!");
            System.out.println("Bem-vindo(a), " + usuarioLogado.getNome() + ".");
        } else {
            System.out.println("\n❌ CPF ou senha incorretos.");
        }

        // Limpar a senha digitada após o uso
        Arrays.fill(senha, ' ');
    }
}
