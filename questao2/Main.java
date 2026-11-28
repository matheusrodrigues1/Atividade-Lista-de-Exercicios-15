import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Cliente> lista = new ArrayList<>();

        int opc = 0;

        do {
            System.out.println("\n===== SISTEMA DE PAGAMENTOS =====");
            System.out.println("1 - Registrar novo pagamento");
            System.out.println("2 - Listar pagamentos de um cliente");
            System.out.println("3 - Cliente com maior volume de compras");
            System.out.println("4 - Cadastrar cliente");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            opc = Integer.parseInt(scanner.nextLine());

            // REGISTRAR PAGAMENTO
            if (opc == 1) {

                try {
                    System.out.print("Digite o CPF do cliente: ");
                    String cpf = scanner.nextLine();

                    Cliente clienteEncontrado = null;

                    for (Cliente c : lista) {
                        if (c.getCpf().replaceAll("\\D", "")
                                .equals(cpf.replaceAll("\\D", ""))) {
                            clienteEncontrado = c;
                        }
                    }

                    if (clienteEncontrado == null) {
                        System.out.println("Cliente nao encontrado!");
                    } else {

                        System.out.println("1 - Cartao de credito");
                        System.out.println("2 - PIX");
                        System.out.println("3 - Boleto");
                        System.out.print("Tipo de pagamento: ");

                        int tipo = Integer.parseInt(scanner.nextLine());

                        System.out.print("Codigo da transacao: ");
                        String codigo = scanner.nextLine();

                        System.out.print("Valor da compra: ");
                        double valor = Double.parseDouble(scanner.nextLine());

                        System.out.print("Data do pagamento (AAAA-MM-DD): ");
                        LocalDate data = LocalDate.parse(scanner.nextLine());

                        Pagamento pagamento = null;

                        if (tipo == 1) {

                            System.out.print("Quantidade de parcelas: ");
                            int parcelas = Integer.parseInt(scanner.nextLine());

                            pagamento = new PagamentoCartao(
                                    codigo, valor, data, parcelas
                            );

                        } else if (tipo == 2) {

                            pagamento = new PagamentoPix(
                                    codigo, valor, data
                            );

                        } else if (tipo == 3) {

                            System.out.print("Dias para o vencimento: ");
                            int dias = Integer.parseInt(scanner.nextLine());

                            pagamento = new PagamentoBoleto(
                                    codigo, valor, data, dias
                            );

                        } else {
                            System.out.println("Tipo de pagamento invalido!");
                        }

                        if (pagamento != null) {
                            clienteEncontrado.adicionarPagamento(pagamento);

                            System.out.println("Pagamento registrado com sucesso!");
                            System.out.println("Valor final: R$ "
                                    + pagamento.calcularValorFinal());
                        }
                    }

                } catch (CpfInvalidoException e) {
                    System.out.println("CPF invalido!");
                } catch (ValorInvalidoException e) {
                    System.out.println("Valor da compra invalido!");
                } catch (Exception e) {
                    System.out.println("Erro ao registrar pagamento!");
                }
            }

            // LISTAR PAGAMENTOS PELO NOME DO CLIENTE
            if (opc == 2) {

                System.out.print("Digite o nome do cliente: ");
                String nome = scanner.nextLine();

                boolean encontrado = false;

                for (Cliente c : lista) {

                    if (c.getNome().equalsIgnoreCase(nome)) {

                        encontrado = true;

                        System.out.println("\nCliente: " + c.getNome());
                        System.out.println("CPF: " + c.getCpf());

                        for (Pagamento p : c.getPagamentos()) {

                            System.out.println("\nCodigo: " + p.getCodigo());
                            System.out.println("Valor da compra: R$ "
                                    + p.getValorCompra());
                            System.out.println("Data: " + p.getDataPagamento());
                            System.out.println("Valor final: R$ "
                                    + p.calcularValorFinal());

                            if (p instanceof PagamentoCartao) {
                                PagamentoCartao cartao = (PagamentoCartao) p;
                                System.out.println("Tipo: Cartao de credito");
                                System.out.println("Parcelas: "
                                        + cartao.getQuantidadeParcelas());

                            } else if (p instanceof PagamentoPix) {
                                System.out.println("Tipo: PIX");

                            } else if (p instanceof PagamentoBoleto) {
                                PagamentoBoleto boleto = (PagamentoBoleto) p;
                                System.out.println("Tipo: Boleto");
                                System.out.println("Dias para vencimento: "
                                        + boleto.getDiasVencimento());
                            }
                        }
                    }
                }

                if (!encontrado) {
                    System.out.println("Cliente nao encontrado!");
                }
            }

            // CLIENTE COM MAIOR VOLUME DE COMPRAS
            if (opc == 3) {

                Cliente maior = null;
                double maiorValor = 0;

                for (Cliente c : lista) {

                    double total = c.calcularVolumeCompras();

                    if (maior == null || total > maiorValor) {
                        maiorValor = total;
                        maior = c;
                    }
                }

                if (maior != null) {
                    System.out.println("\nCliente com maior volume de compras:");
                    System.out.println("Nome: " + maior.getNome());
                    System.out.println("CPF: " + maior.getCpf());
                    System.out.println("Volume de compras: R$ " + maiorValor);
                } else {
                    System.out.println("Nenhum cliente cadastrado!");
                }
            }

            // CADASTRAR CLIENTE
            if (opc == 4) {

                try {
                    System.out.print("Digite o CPF: ");
                    String cpf = scanner.nextLine();

                    boolean duplicado = false;

                    for (Cliente c : lista) {
                        if (c.getCpf().replaceAll("\\D", "")
                                .equals(cpf.replaceAll("\\D", ""))) {
                            duplicado = true;
                        }
                    }

                    if (duplicado) {
                        throw new ClienteDuplicadoException(
                                "Ja existe um cliente com esse CPF!"
                        );
                    }

                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();

                    Cliente cliente = new Cliente(cpf, nome);
                    lista.add(cliente);

                    System.out.println("Cliente cadastrado com sucesso!");

                } catch (CpfInvalidoException e) {
                    System.out.println("CPF deve possuir 11 digitos!");
                } catch (ClienteDuplicadoException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro ao cadastrar cliente!");
                }
            }

        } while (opc != 0);

        System.out.println("Sistema encerrado!");

        scanner.close();
    }
}
