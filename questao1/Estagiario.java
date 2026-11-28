public class Estagiario extends Funcionario {

    public Estagiario(int matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    public double calcularSalario() {
        return super.getSalariobase() * 0.60;
    }
}