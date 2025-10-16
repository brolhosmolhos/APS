package Main;

import model.Cliente;
import DAO.ClienteDAO;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class SistemaAluguel {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Altera o delimitador do scanner para a nova linha, facilitando a leitura de strings
        // O Scanner deve ser fechado corretamente após o uso, mas o escopo do main/método ajuda.
        SistemaAluguel app = new SistemaAluguel();
        app.iniciar();
    }

    public void iniciar() {
        System.out.println("==================================================");
        System.out.println("     SISTEMA DE ALUGUEL DE CARROS - CONSOLE");
        System.out.println("==================================================");

        int opcao;
        do {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha
                processarOpcao(opcao);
            } catch (InputMismatchException e) {
                System.err.println("ERRO: Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); // Limpar o buffer
                opcao = -1; // Garante que o loop continue
            }
        } while (opcao != 0);

        scanner.close();
        System.out.println("Sistema encerrado. Obrigado!");
    }

    private void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL (Clientes) ---");
        System.out.println("1 - Cadastrar Novo Cliente");
        System.out.println("2 - Listar Todos os Clientes");
        System.out.println("3 - Atualizar Dados de Cliente");
        System.out.println("4 - Deletar Cliente");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                cadastrarCliente();
                break;
            case 2:
                listarClientes();
                break;
            case 3:
                atualizarCliente();
                break;
            case 4:
                deletarCliente();
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
    }

    // =======================================================
    // MÉTODOS DE INTERAÇÃO COM O USUÁRIO E O DAO
    // =======================================================

    private void cadastrarCliente() {
        System.out.println("\n--- CADASTRO DE NOVO CLIENTE ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        // O ID é zero, pois será gerado pelo banco de dados (auto_increment)
        Cliente novoCliente = new Cliente(0, nome, cpf, telefone, email, endereco);

        // Chama o DAO para salvar no banco
        clienteDAO.criar(novoCliente);
        System.out.println(">> Cliente " + nome + " cadastrado com sucesso (se o DAO não reportou erro).");
    }

    private void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES CADASTRADOS ---");
        List<Cliente> clientes = clienteDAO.buscarTodos();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente encontrado no banco de dados.");
            return;
        }

        System.out.println(String.format("%-5s | %-30s | %-15s | %s", "ID", "NOME", "CPF", "TELEFONE"));
        System.out.println("---------------------------------------------------------------------------------");
        for (Cliente c : clientes) {
            System.out.println(String.format("%-5d | %-30s | %-15s | %s", c.getIdCliente(), c.getNome(), c.getCpf(), c.getTelefone()));
        }
    }

    private void atualizarCliente() {
        System.out.println("\n--- ATUALIZAÇÃO DE CLIENTE ---");
        System.out.print("Digite o ID do cliente que deseja atualizar: ");
        long id;
        try {
            id = scanner.nextLong();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.err.println("ID inválido.");
            scanner.nextLine();
            return;
        }

        System.out.println("Forneça os novos dados (CPF e ID não podem ser alterados):");
        System.out.print("Novo Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Novo Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Novo Email: ");
        String email = scanner.nextLine();

        System.out.print("Novo Endereço: ");
        String endereco = scanner.nextLine();

        // O CPF e o ID originais devem ser mantidos, então você precisa de uma forma
        // de recuperar o cliente original antes de atualizar, mas para simplificar:
        // Crio um objeto com os novos dados e o ID que será usado no WHERE do DAO.
        Cliente clienteParaAtualizar = new Cliente(id, nome, "CPF_NAO_USADO", telefone, email, endereco);


        if (clienteDAO.atualizar(clienteParaAtualizar)) {
            System.out.println(">> Cliente ID " + id + " atualizado com sucesso!");
        } else {
            System.err.println(">> Falha na atualização. Verifique se o ID existe.");
        }
    }

    private void deletarCliente() {
        System.out.println("\n--- DELETAR CLIENTE ---");
        System.out.print("Digite o ID do cliente que deseja DELETAR permanentemente: ");
        long id;
        try {
            id = scanner.nextLong();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.err.println("ID inválido.");
            scanner.nextLine();
            return;
        }

        System.out.print("Tem certeza que deseja deletar o cliente ID " + id + "? (S/N): ");
        String confirmacao = scanner.nextLine().trim().toUpperCase();

        if (confirmacao.equals("S")) {
            if (clienteDAO.deletar(id)) {
                System.out.println(">> Cliente ID " + id + " DELETADO com sucesso.");
            } else {
                System.err.println(">> Falha na exclusão. O ID pode não existir ou o cliente pode ter contratos associados (Foreign Key).");
            }
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
}