import java.time.LocalDate;

public class PagamentoPix extends Pagamento {

    public PagamentoPix(String codigo, double valorCompra,
                        LocalDate dataPagamento) {

        super(codigo, valorCompra, dataPagamento);
    }

    @Override
    public double calcularValorFinal() {

        if (getValorCompra() <= 500) {
            return getValorCompra() * 0.97;
        }

        return getValorCompra() * 0.95;
    }
}
