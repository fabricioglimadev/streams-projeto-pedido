import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MainClass {

  private static List<Pedido> pedidos = new ArrayList<>();

  public static void main(String[] args) {

    criarPedidos();

    buscarUmPedidoPelaNumero(pedidos, 1);


  }

  private static void criarPedidos() {

    List<PedidoItem> itens1 = new ArrayList<>();
    itens1.add(new PedidoItem("Computador", 10, 1500.0));
    itens1.add(new PedidoItem("Teclado", 5, 100.0));
    itens1.add(new PedidoItem("Mouse", 15, 50.0));
    Pedido pedido1 = new Pedido(1, LocalDate.of(2025, 8, 1), "111.111.111-11", itens1);

    List<PedidoItem> itens2 = new ArrayList<>();
    itens2.add(new PedidoItem("Computador", 1, 1800.0));
    itens2.add(new PedidoItem("Teclado", 3, 99.0));
    itens2.add(new PedidoItem("Mouse", 5, 50.0));
    Pedido pedido2 = new Pedido(2, LocalDate.of(2025, 8, 1), "222.222.222-22", itens2);

    List<PedidoItem> itens3 = new ArrayList<>();
    itens3.add(new PedidoItem("Computador", 1, 1800.0));
    itens3.add(new PedidoItem("Teclado", 3, 99.0));
    itens3.add(new PedidoItem("Mouse", 5, 50.0));
    Pedido pedido3 = new Pedido(3, LocalDate.of(2025, 8, 2), "222.222.222-22", itens3);

    pedidos.add(pedido1);
    pedidos.add(pedido2);
    pedidos.add(pedido3);


  }

  public static void listarPedidosPorIntervaloDeData(List<Pedido> pedidos, LocalDate dataInicial, LocalDate dataFinal) {
    List<Pedido> list = pedidos.stream()
            .filter(p -> !p.getData().isBefore(dataInicial) && !p.getData().isAfter(dataFinal))
            .toList();
    System.out.println(list);

  }

  public static void listarPedidosPelaData(List<Pedido> pedidos, LocalDate data) {
    List<Pedido> list = pedidos.stream().filter(p -> p.getData().equals(data)).toList();
    System.out.println(list);
  }

  public static void listarPedidosPeloCpfCliente(List<Pedido> pedidos, String cpfCliente) {
    List<Pedido> list = pedidos.stream().filter(p -> p.getCpfCliente().equals(cpfCliente)).toList();
    System.out.println(list);
  }

  public static void listarTodosOsPedidos(List<Pedido> pedidos) {
    pedidos.stream().forEach(p -> System.out.println(p));
  }


  public static void exibirValorTotalPorPedido(List<Pedido> pedidos) {
    pedidos.stream().forEach(p -> {
      double soma = p.getItens().stream().mapToDouble(PedidoItem::getPreco).sum();
      System.out.println("Valor total pedido " + p.getNumero() + " : " + soma);
    });

  }

  public static void buscarUmPedidoPelaNumero(List<Pedido> pedidos, int numero) {
    List<Pedido> list = pedidos.stream().filter(p -> p.getNumero() == numero).toList();
    System.out.println(list);
  }


}
