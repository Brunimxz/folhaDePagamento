class Colaborador {

  private final int registro;
  private final String nome;
  private final TipoColaborador tipo;
  private final double vendas;
  private final double percentual;
  private final double valorPeca;
  private final int quantidade;

  private Colaborador(
      int registro,
      String nome,
      TipoColaborador tipo,
      double vendas,
      double percentual,
      double valorPeca,
      int quantidade) {
    this.registro = registro;
    this.nome = nome;
    this.tipo = tipo;
    this.vendas = vendas;
    this.percentual = percentual;
    this.valorPeca = valorPeca;
    this.quantidade = quantidade;
  }

  static Colaborador padrao(int registro, String nome) {
    return new Colaborador(registro, nome, TipoColaborador.PADRAO, 0.0, 0.0, 0.0, 0);
  }

  static Colaborador comissionado(int registro, String nome, double vendas, double percentual) {
    return new Colaborador(registro, nome, TipoColaborador.COMISSIONADO, vendas, percentual, 0.0, 0);
  }

  static Colaborador producao(int registro, String nome, double valorPeca, int quantidade) {
    return new Colaborador(registro, nome, TipoColaborador.PRODUCAO, 0.0, 0.0, valorPeca, quantidade);
  }

  int getRegistro() {
    return registro;
  }

  String getNome() {
    return nome;
  }

  TipoColaborador getTipo() {
    return tipo;
  }

  double calcularSalario(double salarioBase) {
    double salario = salarioBase;

    switch (tipo) {
      case COMISSIONADO:
        salario += vendas * percentual / 100.0;
        break;
      case PRODUCAO:
        salario += valorPeca * quantidade;
        break;
      case PADRAO:
      default:
        break;
    }

    return salario;
  }
}
