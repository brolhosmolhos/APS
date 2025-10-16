package model;

import java.math.BigDecimal;
import model.Enums.StatusVeiculo;

/**
 * Representa um Veículo disponível para aluguel.
 */
public class Veiculo {
    private long idVeiculo;
    private String modelo;
    private String marca;
    private int ano;
    private BigDecimal valorDiaria;
    private StatusVeiculo status;
    private String placa;

    // Construtor
    public Veiculo(long idVeiculo, String modelo, String marca, int ano, BigDecimal valorDiaria, String placa) {
        this.idVeiculo = idVeiculo;
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.valorDiaria = valorDiaria;
        this.placa = placa;
        this.status = StatusVeiculo.DISPONIVEL; // Status inicial
    }

    // Getters
    public long getIdVeiculo() { return idVeiculo; }
    public String getModelo() { return modelo; }
    public String getMarca() { return marca; }
    public int getAno() { return ano; }
    public BigDecimal getValorDiaria() { return valorDiaria; }
    public StatusVeiculo getStatus() { return status; }
    public String getPlaca() { return placa; }

    // Setters
    public void setValorDiaria(BigDecimal valorDiaria) { this.valorDiaria = valorDiaria; }
    public void setStatus(StatusVeiculo status) { this.status = status; }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + placa + ")";
    }
}