import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));
        Scanner scanner = new Scanner(System.in);
        ArrayList<Colaborador> colaboradores = new ArrayList<>();

        int opcao;

        System.out.println("==========================================");
        System.out.println("  PETCARE+ - SISTEMA DE FOLHA DE PAGAMENTO");
        System.out.printf("  Salário Base Padrão: R$ %.2f%n", Colaborador.SALARIO_BASE);
        System.out.println("==========================================");

        do {
            exibirMenu();
            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarColaboradorPadrao(scanner, colaboradores);
                    break;
                case 2:
                    cadastrarColaboradorComissionado(scanner, colaboradores);
                    break;
                case 3:
                    cadastrarColaboradorProducao(scanner, colaboradores);
                    break;
                case 4:
                    gerarFolhaPagamento(colaboradores);
                    break;
                case 5:
                    exibirResumoFolha(colaboradores);
                    break;
                case 0:
                    System.out.println("\nA encerrar o sistema da PetCare+. Até breve!");
                    break;
                default:
                    System.out.println("\n[Aviso] Opção inválida! Escreve um número de 0 a 5.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1 - Cadastrar Colaborador Padrão");
        System.out.println("2 - Cadastrar Colaborador Comissionado");
        System.out.println("3 - Cadastrar Colaborador Produção");
        System.out.println("4 - Gerar Folha de Pagamento");
        System.out.println("5 - Exibir Resumo da Folha");
        System.out.println("0 - Sair do Programa");
    }

    private static void cadastrarColaboradorPadrao(Scanner scanner, ArrayList<Colaborador> colaboradores) {
        System.out.println("\n--- Cadastro: Colaborador Padrão ---");
        int matricula = lerMatriculaUnica(scanner, colaboradores);
        String nome = lerTextoObrigatorio(scanner, "Nome completo: ");

        ColaboradorPadrao colaborador = new ColaboradorPadrao(matricula, nome);
        colaboradores.add(colaborador);
        System.out.println("[Sucesso] Colaborador Padrão registado!");
    }

    private static void cadastrarColaboradorComissionado(Scanner scanner, ArrayList<Colaborador> colaboradores) {
        System.out.println("\n--- Cadastro: Colaborador Comissionado ---");
        int matricula = lerMatriculaUnica(scanner, colaboradores);
        String nome = lerTextoObrigatorio(scanner, "Nome completo: ");
        double valorVendas = lerDecimalNaoNegativo(scanner, "Valor total de vendas no mês (R$): ");
        double percentualComissao = lerDecimalNaoNegativo(scanner, "Percentual de comissão (%): ");

        ColaboradorComissionado colaborador = new ColaboradorComissionado(
                matricula, nome, valorVendas, percentualComissao
        );
        colaboradores.add(colaborador);
        System.out.println("[Sucesso] Colaborador Comissionado registado!");
    }

    private static void cadastrarColaboradorProducao(Scanner scanner, ArrayList<Colaborador> colaboradores) {
        System.out.println("\n--- Cadastro: Colaborador Produção ---");
        int matricula = lerMatriculaUnica(scanner, colaboradores);
        String nome = lerTextoObrigatorio(scanner, "Nome completo: ");
        int quantidadePecas = lerInteiroNaoNegativo(scanner, "Quantidade de peças produzidas: ");
        double valorPorPeca = lerDecimalNaoNegativo(scanner, "Valor por peça (R$): ");

        ColaboradorProducao colaborador = new ColaboradorProducao(
                matricula, nome, quantidadePecas, valorPorPeca
        );
        colaboradores.add(colaborador);
        System.out.println("[Sucesso] Colaborador de Produção registado!");
    }

    private static void gerarFolhaPagamento(ArrayList<Colaborador> colaboradores) {
        System.out.println("\n=== FOLHA DE PAGAMENTO - PETCARE+ ===");
        if (colaboradores.isEmpty()) {
            System.out.println("Ainda não existem colaboradores registados.");
            return;
        }

        for (Colaborador c : colaboradores) {
            c.exibirDados();
        }
    }

    private static void exibirResumoFolha(ArrayList<Colaborador> colaboradores) {
        System.out.println("\n=== RESUMO DA FOLHA DE PAGAMENTO ===");
        int totalColaboradores = calcularQuantidadeColaboradores(colaboradores);
        double somaTotal = calcularSomaTotalFolha(colaboradores);
        double mediaSalarial = calcularMediaSalarial(colaboradores);

        System.out.println("Quantidade total de colaboradores: " + totalColaboradores);
        System.out.printf("Soma total da folha de pagamento: R$ %.2f%n", somaTotal);
        System.out.printf("Média salarial dos colaboradores: R$ %.2f%n", mediaSalarial);
    }

    private static int calcularQuantidadeColaboradores(ArrayList<Colaborador> colaboradores) {
        return colaboradores.size();
    }

    private static double calcularSomaTotalFolha(ArrayList<Colaborador> colaboradores) {
        double soma = 0.0;
        for (Colaborador c : colaboradores) {
            soma += c.calcularSalarioFinal();
        }
        return soma;
    }

    private static double calcularMediaSalarial(ArrayList<Colaborador> colaboradores) {
        if (colaboradores.isEmpty()) {
            return 0.0;
        }
        return calcularSomaTotalFolha(colaboradores) / colaboradores.size();
    }

    private static int lerMatriculaUnica(Scanner scanner, ArrayList<Colaborador> colaboradores) {
        while (true) {
            int matricula = lerInteiro(scanner, "Matrícula (número inteiro positivo): ");
            if (matricula <= 0) {
                System.out.println("[Erro] A matrícula deve ser maior que zero.");
                continue;
            }
            if (matriculaExiste(colaboradores, matricula)) {
                System.out.println("[Erro] Já existe um colaborador com essa matrícula. Escreve outra.");
                continue;
            }
            return matricula;
        }
    }

    private static boolean matriculaExiste(ArrayList<Colaborador> colaboradores, int matricula) {
        for (Colaborador c : colaboradores) {
            if (c.getMatricula() == matricula) {
                return true;
            }
        }
        return false;
    }

    private static String lerTextoObrigatorio(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty()) {
                return entrada;
            }
            System.out.println("[Erro] Este campo não pode ficar vazio.");
        }
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("[Erro] Escreve um número inteiro válido.");
            }
        }
    }

    private static int lerInteiroNaoNegativo(Scanner scanner, String mensagem) {
        while (true) {
            int valor = lerInteiro(scanner, mensagem);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("[Erro] O valor não pode ser negativo.");
        }
    }

    private static double lerDecimalNaoNegativo(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String linha = scanner.nextLine().trim().replace(",", ".");
            try {
                double valor = Double.parseDouble(linha);
                if (Double.isNaN(valor) || Double.isInfinite(valor) || valor < 0) {
                    System.out.println("[Erro] Escreve um número decimal válido e não negativo.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("[Erro] Escreve um número válido (ex.: 1500.00 ou 10).");
            }
        }
    }
}