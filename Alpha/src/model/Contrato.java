package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import model.Enums.StatusContrato;

/**
 * Representa um Contrato de Aluguel de um Veículo.
 * Contém referências (objetos) a Cliente, Veiculo e Funcionario.
 */
public class Contrato {
    private long idContrato;
    private Cliente cliente;
    private Veiculo veiculo;
    private Funcionario funcionario;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private BigDecimal valorTotal;
    private StatusContrato status;

    // Construtor
    public Contrato(long idContrato, Cliente cliente, Veiculo veiculo, Funcionario funcionario, LocalDate dataInicio, LocalDate dataFim) {
        this.idContrato = idContrato;
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.funcionario = funcionario;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.status = StatusContrato.ABERTO;
        this.valorTotal = calcularValorTotal(veiculo.getValorDiaria(), dataInicio, dataFim);
    }

    // Método de Cálculo (Lógica de Negócio)
    private BigDecimal calcularValorTotal(BigDecimal valorDiaria, LocalDate inicio, LocalDate fim) {
        // Calcula o número de dias entre as datas (inclusivo, precisa ajustar a lógica)
        long dias = ChronoUnit.DAYS.between(inicio, fim) + 1;
        // Multiplica o número de dias pelo valor da diária
        return valorDiaria.multiply(BigDecimal.valueOf(dias));
    }

    // Getters
    public long getIdContrato() { return idContrato; }
    public Cliente getCliente() { return cliente; }
    public Veiculo getVeiculo() { return veiculo; }
    public Funcionario getFuncionario() { return funcionario; }
    public LocalDate getDataInicio() { return dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public StatusContrato getStatus() { return status; }

    // Setters (Exemplo)
    public void setStatus(StatusContrato status) { this.status = status; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; } // Permite ajustes
    // Em um sistema real, a mudança de dataFim recalcularia o valorTotal.

    @Override
    public String toString() {
        return String.format("Contrato #%d - Cliente: %s - Veículo: %s - Total: R$ %s - Status: %s",
                idContrato, cliente.getNome(), veiculo.getPlaca(), valorTotal, status);
    }
}