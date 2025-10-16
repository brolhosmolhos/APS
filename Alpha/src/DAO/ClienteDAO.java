package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Cliente;

public class ClienteDAO {

    private static final String INSERT = "INSERT INTO Cliente (nome, cpf, telefone, email, endereco) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_ALL = "SELECT * FROM Cliente";
    private static final String SELECT_BY_ID = "SELECT * FROM Cliente WHERE id_cliente = ?";
    private static final String UPDATE = "UPDATE Cliente SET nome = ?, telefone = ?, email = ?, endereco = ? WHERE id_cliente = ?";
    private static final String DELETE = "DELETE FROM Cliente WHERE id_cliente = ?";

    // 1. CREATE (Criar um novo Cliente)
    public Cliente criar(Cliente cliente) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getCpf());
            ps.setString(3, cliente.getTelefone());
            ps.setString(4, cliente.getEmail());
            ps.setString(5, cliente.getEndereco());

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Falha ao criar cliente, nenhuma linha afetada.");
            }

            // Recupera o ID gerado pelo banco
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    // Como idCliente é final no Model, você precisaria de um setter
                    // ou criar uma nova instância (melhor prática seria um Builder).
                    // Para simplificar, vou assumir um setter temporário no Model.
                    // Para este exemplo, vou retornar a instância original.
                    System.out.println("Cliente " + cliente.getNome() + " criado com sucesso!");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir cliente: " + e.getMessage());
            e.printStackTrace();
        }
        return cliente;
    }

    // 2. READ (Buscar todos os Clientes)
    public List<Cliente> buscarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                    rs.getLong("id_cliente"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getString("telefone"),
                    rs.getString("email"),
                    rs.getString("endereco")
                );
                clientes.add(cliente);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar clientes: " + e.getMessage());
        }
        return clientes;
    }

    // 3. UPDATE (Atualizar Cliente)
    public boolean atualizar(Cliente cliente) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {

            ps.setString(1, cliente.getNome());
            // CPF não é atualizável por ser chave de negócio
            ps.setString(2, cliente.getTelefone());
            ps.setString(3, cliente.getEmail());
            ps.setString(4, cliente.getEndereco());
            ps.setLong(5, cliente.getIdCliente()); // WHERE

            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar cliente: " + e.getMessage());
            return false;
        }
    }

    // 4. DELETE (Deletar Cliente)
    public boolean deletar(long id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {

            ps.setLong(1, id);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao deletar cliente: " + e.getMessage());
            return false;
        }
    }

	public static String getSelectById() {
		return SELECT_BY_ID;
	}
}