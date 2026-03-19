
public class Example {
    public static void main(String[] args) {
        /*String direction = "UP";
        Direcction direction = Direcction.RIGHT;
        direction = Direcction.LEFT;
        direction = Direcction.UP;*/
        OrderStatus order1 = OrderStatus.PENDING;
        processOrder(order1);
        order1 = OrderStatus.CANCELLED;
        order1 = OrderStatus.DELIVER;

        switch (order1){
            case PENDING -> System.out.println("Tu pedido esta pendiente de ser procesado ");
            case PROCESSING-> System.out.println("Tu pedido ya se esta procesando ");
            case SHIPPED -> System.out.println("Tu pedido ha sido envidado ");
            case DELIVER -> System.out.println("Tu pedido ha sido entregado ");
            case CANCELLED -> System.out.println("Tu pedido ha sido cancelado ");
            default -> System.out.println("Tu pedido no tiene estado ");
        }
    }
    static void processOrder(OrderStatus status){
        System.out.println("Procesando Pedido con estado: " + status);
    }
}
