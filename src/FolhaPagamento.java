import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class FolhaPagamento {

  private static final double SALARIO_BASE = 2000.0;
  private static final Locale LOCALE_BRASIL = Locale.forLanguageTag("pt-BR");

  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      List<Colaborador> lista = new ArrayList<>();
      int opcao;

      try {
        do {
          exibirMenu();
          opcao = lerInteiro(sc, "Escolha: ");

          switch (opcao) {
            case 1:
              cadastrar(sc, lista);
              break;
            case 2:
              listar(lista);
              break;
            case 3:
              calcular(lista);
              break;
            case 4:
              System.out.println("Encerrando...");
              break;
            default:
              System.out.println("Opcao invalida!");
          }
        } while (opcao != 4);
      } catch (IllegalStateException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  private static void exibirMenu() {
    System.out.println("\n=== MENU ===");
    System.out.println("1 - Cadastrar colaborador");
    System.out.println("2 - Listar colaboradores");
    System.out.println("3 - Calcular folha");
    System.out.println("4 - Sair");
  }

  private static void cadastrar(Scanner sc, List<Colaborador> lista) {
    int registro = lerInteiro(sc, "Registro: ");
    String nome = lerTextoNaoVazio(sc, "Nome: ");
    TipoColaborador tipo = lerTipoColaborador(sc);

    Colaborador colaborador;

    switch (tipo) {
      case COMISSIONADO:
        double vendas = lerDouble(sc, "Valor de vendas: ");
        double percentual = lerDouble(sc, "Percentual de comissao: ");
        colaborador = Colaborador.comissionado(registro, nome, vendas, percentual);
        break;
      case PRODUCAO:
        double valorPeca = lerDouble(sc, "Valor por peca: ");
        int quantidade = lerInteiro(sc, "Quantidade produzida: ");
        colaborador = Colaborador.producao(registro, nome, valorPeca, quantidade);
        break;
      case PADRAO:
      default:
        colaborador = Colaborador.padrao(registro, nome);
        break;
    }

    lista.add(colaborador);
    System.out.println("Colaborador cadastrado com sucesso!");
  }

  private static void listar(List<Colaborador> lista) {
    if (lista.isEmpty()) {
      System.out.println("Nenhum colaborador cadastrado.");
      return;
    }

    System.out.println("\n=== COLABORADORES ===");
    for (Colaborador colaborador : lista) {
      System.out.printf(
          LOCALE_BRASIL,
          "Registro: %d%nNome: %s%nTipo: %s%n",
          colaborador.getRegistro(),
          colaborador.getNome(),
          colaborador.getTipo().getDescricao());
    }
  }

  private static void calcular(List<Colaborador> lista) {
    if (lista.isEmpty()) {
      System.out.println("Nenhum colaborador cadastrado.");
      return;
    }

    System.out.println("\n=== FOLHA ===");
    for (Colaborador colaborador : lista) {
      System.out.printf(
          LOCALE_BRASIL,
          "Nome: %s%nTipo: %s%nSalario final: R$ %,.2f%n%n",
          colaborador.getNome(),
          colaborador.getTipo().getDescricao(),
          colaborador.calcularSalario(SALARIO_BASE));
    }
  }

  private static TipoColaborador lerTipoColaborador(Scanner sc) {
    while (true) {
      int codigo = lerInteiro(sc, "Escolha o tipo (1-Padrao | 2-Comissionado | 3-Producao): ");

      try {
        return TipoColaborador.fromCodigo(codigo);
      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  private static int lerInteiro(Scanner sc, String mensagem) {
    while (true) {
      System.out.print(mensagem);
      String entrada = lerLinha(sc).trim();

      try {
        return Integer.parseInt(entrada);
      } catch (NumberFormatException e) {
        System.out.println("Valor invalido. Tente novamente.");
      }
    }
  }

  private static double lerDouble(Scanner sc, String mensagem) {
    while (true) {
      System.out.print(mensagem);
      String entrada = lerLinha(sc).trim().replace(',', '.');

      try {
        return Double.parseDouble(entrada);
      } catch (NumberFormatException e) {
        System.out.println("Valor invalido. Tente novamente.");
      }
    }
  }

  private static String lerTextoNaoVazio(Scanner sc, String mensagem) {
    while (true) {
      System.out.print(mensagem);
      String texto = lerLinha(sc).trim();

      if (!texto.isEmpty()) {
        return texto;
      }

      System.out.println("O texto nao pode ficar vazio.");
    }
  }

  private static String lerLinha(Scanner sc) {
    if (!sc.hasNextLine()) {
      throw new IllegalStateException("Entrada encerrada.");
    }

    return sc.nextLine();
  }
}
