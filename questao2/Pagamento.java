import java.time.LocalDate;

public abstract class Pagamento {

    private String codigo;
    private double valorCompra;
    private LocalDate dataPagamento;

    public Pagamento(String codigo, double valorCompra, LocalDate dataPagamento) {

        if (valorCompra <= 0) {
            throw new ValorInvalidoException("Valor da compra invalido!");
        }

        this.codigo = codigo;
        this.valorCompra = valorCompra;
        this.dataPagamento = dataPagamento;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public abstract double calcularValorFinal();
}
