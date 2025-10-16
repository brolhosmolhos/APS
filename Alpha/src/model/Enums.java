package model;

/**
 * Contém todos os enums usados no modelo.
 */
public class Enums {
    public enum StatusVeiculo {
        DISPONIVEL,
        ALUGADO,
        MANUTENCAO
    }

    public enum StatusContrato {
        ABERTO,
        CONCLUIDO,
        CANCELADO,
        ATRASADO
    }

    public enum FormaPagamento {
        PIX,
        CARTAO_CREDITO,
        CARTAO_DEBITO,
        BOLETO,
        TRANSFERENCIA
    }
}