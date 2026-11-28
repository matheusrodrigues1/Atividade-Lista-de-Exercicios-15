
import java.time.LocalDate;

public class PagamentoCartao extends Pagamento {

    private int quantidadeParcelas;

    public PagamentoCartao(String codigo, double valorCompra,
                           LocalDate dataPagamento, int quantidadeParcelas) {

        super(codigo, valorCompra, dataPagamento);
        this.quantidadeParcelas = quantidadeParcelas;
    }

    public int getQuantidadeParcelas() {
        return quantidadeParcelas;
    }

    @Override
    public double calcularValorFinal() {

        if (quantidadeParcelas == 1) {
            return getValorCompra();
        }

        if (quantidadeParcelas >= 2 && quantidadeParcelas <= 6) {
            return getValorCompra() * 1.05;
        }

        if (quantidadeParcelas >= 7 && quantidadeParcelas <= 12) {
            return getValorCompra() * 1.10;
        }

        return getValorCompra();
    }
}
