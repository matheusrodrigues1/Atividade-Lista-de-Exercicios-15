public class Gerente extends Funcionario {

    public Gerente(int matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    public double calcularSalario() {
        return super.getSalariobase() * 1.20;
    }
}