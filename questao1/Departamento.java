import java.util.ArrayList;
import java.util.List;

public class Departamento {

    private int codigo;
    private String nome;
    private String sigla;
    private List<Funcionario> funcionarios;

    public Departamento(int codigo, String nome, String sigla) {
        this.codigo = codigo;
        this.nome = nome;
        this.sigla = sigla;
        this.funcionarios = new ArrayList<>();
    }

    public void addFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    public double calcularFolhaPagamento() {
        double total = 0;

        for (Funcionario funcionario : funcionarios) {
            total += funcionario.calcularSalario();
        }

        return total;
    }

    public int quantidadeFuncionarios() {
        return funcionarios.size();
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }
}