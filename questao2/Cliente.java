import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String cpf;
    private String nome;
    private List<Pagamento> pagamentos;

    public Cliente(String cpf, String nome) {
        if (cpf.replaceAll("\\D", "").length() != 11) {
            throw new CpfInvalidoException("CPF deve possuir 11 digitos!");
        }

        this.cpf = cpf;
        this.nome = nome;
        this.pagamentos = new ArrayList<>();
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public List<Pagamento> getPagamentos() {
        return pagamentos;
    }

    public void adicionarPagamento(Pagamento pagamento) {
        this.pagamentos.add(pagamento);
    }

    public double calcularVolumeCompras() {
        double total = 0;

        for (Pagamento p : pagamentos) {
            total += p.calcularValorFinal();
        }

        return total;
    }
}
