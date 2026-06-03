enum TipoColaborador {
  PADRAO(1, "Padrao"),
  COMISSIONADO(2, "Comissionado"),
  PRODUCAO(3, "Producao");

  private final int codigo;
  private final String descricao;

  TipoColaborador(int codigo, String descricao) {
    this.codigo = codigo;
    this.descricao = descricao;
  }

  int getCodigo() {
    return codigo;
  }

  String getDescricao() {
    return descricao;
  }

  static TipoColaborador fromCodigo(int codigo) {
    for (TipoColaborador tipo : values()) {
      if (tipo.codigo == codigo) {
        return tipo;
      }
    }

    throw new IllegalArgumentException("Tipo invalido. Escolha 1, 2 ou 3.");
  }
}
