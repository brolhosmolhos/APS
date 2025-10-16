package model;

/**
 * Representa um Funcionário que gerencia os contratos.
 */
public class Funcionario {
    private long idFuncionario;
    private String nome;
    private String cargo;
    private String login;
    private String senha; // Em um sistema real, a senha deve ser hasheada!

    // Construtor
    public Funcionario(long idFuncionario, String nome, String cargo, String login, String senha) {
        this.idFuncionario = idFuncionario;
        this.nome = nome;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
    }

    // Getters
    public long getIdFuncionario() { return idFuncionario; }
    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
    public String getLogin() { return login; }
    // NUNCA retorne a senha em um getter em um sistema real! (Aqui é para fins de modelo)
    public String getSenha() { return senha; }

    // Setters
    public void setCargo(String cargo) { this.cargo = cargo; }
    public void setLogin(String login) { this.login = login; }
    public void setSenha(String senha) { this.senha = senha; }

    @Override
    public String toString() {
        return nome + " (" + cargo + ")";
    }
}