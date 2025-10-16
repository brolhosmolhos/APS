package model;

/**
 * Representa um Cliente do sistema de aluguel.
 */
public class Cliente {
    private long idCliente;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String endereco;

    // Construtor
    public Cliente(long idCliente, String nome, String cpf, String telefone, String email, String endereco) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    // Getters
    public long getIdCliente() { return idCliente; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }
    public String getEndereco() { return endereco; }

    // Setters (Para permitir atualizações)
    // Note: idCliente deve ser imutável após a criação, então não tem setter.
    public void setNome(String nome) { this.nome = nome; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setEmail(String email) { this.email = email; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}