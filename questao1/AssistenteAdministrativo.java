public class AssistenteAdministrativo extends Funcionario {

    public AssistenteAdministrativo(int matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    public double calcularSalario() {
        return super.getSalariobase() * 1.05;
    }
}