
import java.time.LocalDate;

public class PagamentoBoleto extends Pagamento {

    private int diasVencimento;

    public PagamentoBoleto(String codigo, double valorCompra, LocalDate dataPagamento, int diasVencimento) {

        super(codigo, valorCompra, dataPagamento);
        this.diasVencimento = diasVencimento;
    }

    public int getDiasVencimento() {
        return diasVencimento;
    }

    @Override
    public double calcularValorFinal() {

        if (diasVencimento <= 5) {
            return getValorCompra() * 0.98;
        }

        if (diasVencimento >= 6 && diasVencimento <= 10) {
            return getValorCompra();
        }

        return getValorCompra() * 1.02;
    }
}
