public class PedidoItem {

  private String produto;
  private int quantidade;
  private double preco;

  public PedidoItem(String produto, int quantidade, double preco) {
    this.produto = produto;
    this.quantidade = quantidade;
    this.preco = preco;
  }

  public String getProduto() {
    return produto;
  }

  public int getQuantidade() {
    return quantidade;
  }

  public double getPreco() {
    return preco;
  }

  @Override
  public String toString() {
    return "PedidoItem{" +
            "produto='" + produto + '\'' +
            ", quantidade=" + quantidade +
            ", preco=" + preco +
            '}';
  }
}
