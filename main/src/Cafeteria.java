public class Cafeteria {
    public static void main(String[] args) {
        String[] nombres = {"Café americano", "Capuchino", "Jugo naranja", "Tostada",
                "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};
        char[] categorias = {'B', 'B', 'F', 'C', 'P'};
        int[] pedidoProducto = {0, 2, 1, 4, 0, 3, 4};
        int[] pedidoCantidad = {2, 1, 3, 1, 1, 2, 10};
        int BrownieStock = 10;

        double monto;
        do {
            monto = -50;
            System.out.println("Monto ingresado: " + monto);
            if (monto <= 0) {
                System.out.println("Inserte un monto válido");
            }
            monto = 100;
        } while (monto <= 0);

        System.out.println("Apertura de caja: $" + monto);
        double totalRecaudado = 0;
        double mayorPedido = 0;
        int pedidoMayor = 0;
        System.out.println("MENU");
        for (int i = 0; i < pedidoProducto.length; i++) {
            int indice = pedidoProducto[i];
            int cantidad = pedidoCantidad[i];
            String nombre = nombres[indice];
            double precio = precios[indice];
            char categoria = categorias[indice];
            String descripcionCategoria;
            switch (categoria) {
                case 'B':
                    descripcionCategoria = "Bebida caliente";
                    break;
                case 'F':
                    descripcionCategoria = "Bebida fría";
                    break;
                case 'C':
                    descripcionCategoria = "Comida";
                    break;
                case 'P':
                    descripcionCategoria = "Postre";
                    break;
                default:
                    descripcionCategoria = "Desconocida";
            }
            System.out.println("Pedido #" + (i + 1));
            System.out.println("Producto: " + nombre);
            if (nombre.equals("Brownie") && cantidad > BrownieStock) {
                System.out.println("Producto Agotado");
                continue;
            } else if (nombre.equals("Brownie") && BrownieStock > cantidad) {
                BrownieStock -= cantidad;
            }
            double subtotal = precio * cantidad;
            if (subtotal > 12000) {
                subtotal -= subtotal * 0.1;
            }
            System.out.println("Cantidad: " + cantidad);
            System.out.println("Categoría: " + descripcionCategoria);
            System.out.println("Subtotal: $" + subtotal);
            totalRecaudado += subtotal;
            if (subtotal > mayorPedido) {
                mayorPedido = subtotal;
                pedidoMayor = i + 1;
            }
        }
        System.out.println("Total pedidos procesados: " + pedidoProducto.length);
        System.out.println("Total recaudado: $" + totalRecaudado);
        System.out.println("Pedido de mayor valor: #" + pedidoMayor);
    }
}
