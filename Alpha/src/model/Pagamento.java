package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import model.Enums.FormaPagamento;

/**
 * Representa o Pagamento associado a um Contrato (relação 1:1).
 */
public class Pagamento {
    private long idPagamento;
    private Contrato contrato;
    private BigDecimal valor;
    private LocalDate dataPagamento;
    private FormaPagamento formaPagamento;

    // Construtor
    public Pagamento(long idPagamento, Contrato contrato, BigDecimal valor, FormaPagamento formaPagamento) {
        this.idPagamento = idPagamento;
        this.contrato = contrato;
        this.valor = valor;
        this.dataPagamento = LocalDate.now(); // Assume que a data é o momento da criação
        this.formaPagamento = formaPagamento;
    }

    // Getters
    public long getIdPagamento() { return idPagamento; }
    public Contrato getContrato() { return contrato; }
    public BigDecimal getValor() { return valor; }
    public LocalDate getDataPagamento() { return dataPagamento; }
    public FormaPagamento getFormaPagamento() { return formaPagamento; }

    // Setters
    // Geralmente, pagamentos não são editáveis após o registro,
    // mas se for necessário:
    // public void setValor(BigDecimal valor) { this.valor = valor; }

    @Override
    public String toString() {
        return String.format("Pagamento #%d - Contrato #%d - Valor: R$ %s - Forma: %s",
                idPagamento, contrato.getIdContrato(), valor, formaPagamento);
    }
}