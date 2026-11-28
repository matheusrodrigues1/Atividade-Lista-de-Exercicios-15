abstract public class Funcionario {
    private int matricula;
    private String nome;
    private double salarioBase;

    public Funcionario(int matricula, String nome, double salarioBase){
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    // abstrato
    abstract public double calcularSalario();


    //concretos
    public void aplicarAumento(double percentual) {
        if (percentual < 0) {
            throw new ValorInvalidoException("Percentual invalido!");
        }

        this.salarioBase += this.salarioBase * (percentual / 100);
    }

    public int getMatricula(){
        return matricula;
    }

    public void setMatricula(int matricula){
        this.matricula = matricula;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public double getSalariobase(){
        return salarioBase;
    }

    public void setSalariobase(int salarioBase)  throws Exception {
        if (salarioBase < 0) {
            throw new ValorInvalidoException("O salario nao pode ser menor que zero!");
        }

        this.salarioBase = salarioBase;
    }
}

// matrícula, nome e salário base.