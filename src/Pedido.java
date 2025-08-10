import java.time.LocalDate;
import java.util.List;

public class Pedido {

  private long numero;
  private LocalDate data;
  private String cpfCliente;
  private List<PedidoItem> itens;

  public Pedido(long numero, LocalDate data, String cpfCliente, List<PedidoItem> itens) {
    this.numero = numero;
    this.data = data;
    this.cpfCliente = cpfCliente;
    this.itens = itens;
  }

  public long getNumero() {
    return numero;
  }

  public LocalDate getData() {
    return data;
  }

  public String getCpfCliente() {
    return cpfCliente;
  }

  public List<PedidoItem> getItens() {
    return itens;
  }

  @Override
  public String toString() {
    return "Pedido{" +
            "numero=" + numero +
            ", data=" + data +
            ", cpfCliente='" + cpfCliente + '\'' +
            ", itens=" + itens +
            '}';
  }
}
