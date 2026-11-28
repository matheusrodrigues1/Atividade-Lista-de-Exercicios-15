
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Departamento> departamentos = new ArrayList<>();

        int opc = 0;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Departamento");
            System.out.println("2 - Cadastrar Funcionario");
            System.out.println("3 - Aplicar aumento");
            System.out.println("4 - Listar funcionarios");
            System.out.println("5 - Listar departamentos");
            System.out.println("6 - Exibir folha de pagamento");
            System.out.println("0 - Sair");

            System.out.print("Opc: ");
            opc = scanner.nextInt();

            // Cadastrar Departamento
            if (opc == 1) {

                System.out.print("Digite o codigo: ");
                int codigo = scanner.nextInt();

                System.out.print("Digite o nome: ");
                String nome = scanner.next();

                System.out.print("Digite a sigla: ");
                String sigla = scanner.next();

                Departamento departamento = new Departamento(codigo, nome, sigla);
                departamentos.add(departamento);
            }

            // Cadastrar Funcionario
            if (opc == 2) {

                System.out.print("Digite a sigla do Departamento: ");
                String sigla = scanner.next();

                try {

                    Departamento departamentoEncontrado = null;

                    for (Departamento d : departamentos) {
                        if (sigla.equalsIgnoreCase(d.getSigla())) {
                            departamentoEncontrado = d;
                        }
                    }

                    if (departamentoEncontrado == null) {
                        throw new DepartamentoNaoEncontradoException("Departamento nao encontrado!");
                    }

                    System.out.println("1 - Gerente");
                    System.out.println("2 - Assistente Administrativo");
                    System.out.println("3 - Estagiario");

                    System.out.print("Tipo de funcionario: ");
                    int tipo = scanner.nextInt();

                    System.out.print("Digite a matricula: ");
                    int matricula = scanner.nextInt();

                    System.out.print("Digite o nome: ");
                    String nome = scanner.next();

                    System.out.print("Digite o salario base: ");
                    double salarioBase = scanner.nextDouble();

                    Funcionario funcionario = null;

                    if (tipo == 1) {
                        funcionario = new Gerente(matricula, nome, salarioBase);
                    }

                    if (tipo == 2) {
                        funcionario = new AssistenteAdministrativo(matricula, nome, salarioBase);
                    }

                    if (tipo == 3) {
                        funcionario = new Estagiario(matricula, nome, salarioBase);
                    }

                    if (funcionario != null) {
                        departamentoEncontrado.addFuncionario(funcionario);
                        System.out.println("Funcionario cadastrado!");
                    } else {
                        System.out.println("Tipo de funcionario invalido!");
                    }

                } catch (DepartamentoNaoEncontradoException e) {
                    System.out.println("Departamento nao encontrado!");
                } catch (ValorInvalidoException e) {
                    System.out.println("Salario invalido!");
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro inesperado!");
                }
            }

            // Aplicar aumento aos funcionarios de um Departamento
            if (opc == 3) {

                System.out.print("Digite a sigla do Departamento: ");
                String sigla = scanner.next();

                try {

                    Departamento departamentoEncontrado = null;

                    for (Departamento d : departamentos) {
                        if (sigla.equalsIgnoreCase(d.getSigla())) {
                            departamentoEncontrado = d;
                        }
                    }

                    if (departamentoEncontrado == null) {
                        throw new DepartamentoNaoEncontradoException("Departamento nao encontrado!");
                    }

                    System.out.print("Digite o percentual de aumento: ");
                    double percentual = scanner.nextDouble();

                    if (percentual < 0) {
                        throw new ValorInvalidoException("Percentual invalido!");
                    }

                    for (Funcionario f : departamentoEncontrado.getFuncionarios()) {
                        f.aplicarAumento(percentual);
                    }

                    System.out.println("Aumento aplicado com sucesso!");

                } catch (DepartamentoNaoEncontradoException e) {
                    System.out.println("Departamento nao encontrado!");
                } catch (ValorInvalidoException e) {
                    System.out.println("Valor invalido!");
                }
            }

            // Listar funcionarios de um Departamento
            if (opc == 4) {

                System.out.print("Digite a sigla do Departamento: ");
                String sigla = scanner.next();

                try {

                    Departamento departamentoEncontrado = null;

                    for (Departamento d : departamentos) {
                        if (sigla.equalsIgnoreCase(d.getSigla())) {
                            departamentoEncontrado = d;
                        }
                    }

                    if (departamentoEncontrado == null) {
                        throw new DepartamentoNaoEncontradoException("Departamento nao encontrado!");
                    }

                    for (Funcionario f :
                            departamentoEncontrado.getFuncionarios()) {

                        System.out.println("--------------------");
                        System.out.println("Matricula: " + f.getMatricula());
                        System.out.println("Nome: " + f.getNome());

                        System.out.printf("Salario: R$ %.2f%n", f.calcularSalario());
                    }

                } catch (DepartamentoNaoEncontradoException e) {
                    System.out.println("Departamento nao encontrado!");
                }
            }

            // Listar todos os Departamentos
            if (opc == 5) {

                for (Departamento d : departamentos) {

                    System.out.println("--------------------");
                    System.out.println("Codigo: " + d.getCodigo());
                    System.out.println("Nome: " + d.getNome());
                    System.out.println("Sigla: " + d.getSigla());

                    System.out.println("Quantidade de funcionarios: " + d.getFuncionarios().size());

                    System.out.printf("Folha de pagamento: R$ %.2f%n", d.calcularFolhaPagamento());
                }
            }

            // Exibir folha de pagamento
            if (opc == 6) {

                double totalGeral = 0;

                for (Departamento d : departamentos) {

                    for (Funcionario f : d.getFuncionarios()) {

                        System.out.println("--------------------");
                        System.out.println("Nome: " + f.getNome());

                        System.out.printf("Salario: R$ %.2f%n", f.calcularSalario());

                        totalGeral += f.calcularSalario();
                    }
                }

                System.out.println("--------------------");

                System.out.printf("TOTAL GERAL: R$ %.2f%n", totalGeral);
            }

        } while (opc != 0);

        scanner.close();
    }
}
