public class Cafeteria {

    public static void main(String[] args) {

        String[] nombres = {"Café americano", "Capuchino", "Jugo naranja", "Tostada", "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};
        char[] categorias = {'B', 'B', 'F', 'C', 'P'};

        int[] pedidoProducto = {0, 2, 1, 4, 0, 3};
        int[] pedidoCantidad = {2, 1, 3, 1, 1, 2};

        int stockBrownie = 10;
    //procesamient de pedidos
        System.out.println("=== procesamiento de pedidos ===\n");

        for (int i = 0; i < pedidoProducto.length; i++) {

            int producto = pedidoProducto[i];
            int cantidad = pedidoCantidad[i];

            String nombre = nombres[producto];
            double precio = precios[producto];
            char categoria = categorias[producto];

            imprimirEncabezado(i, nombre, cantidad);

            // inventario
            if (!validarInventario(producto, cantidad, stockBrownie)) {
                continue;
            }

            // actualizar stock a brownie
            if (producto == 4) {
                stockBrownie -= cantidad;
            }

            String nombreCategoria = obtenerCategoria(categoria);

            double subtotal = calcularSubtotal(precio, cantidad);
            double totalFinal = aplicarDescuento(subtotal);

            imprimirDetalle(nombreCategoria, subtotal, totalFinal);
        }

        System.out.println("\nStock final Brownie: " + stockBrownie);
    }

    // funciones

    public static void imprimirEncabezado(int i, String nombre, int cantidad) {
        System.out.println("Pedido #" + (i + 1));
        System.out.println("Producto: " + nombre);
        System.out.println("Cantidad: " + cantidad);
    }

    public static boolean validarInventario(int producto, int cantidad, int stockBrownie) {
        if (producto == 4 && cantidad > stockBrownie) {
            System.out.println("❌ Producto agotado (Brownie)");
            System.out.println("-----------------------------");
            return false;
        }
        return true;
    }

    public static String obtenerCategoria(char categoria) {
        switch (categoria) {
            case 'B':
                return "Bebida caliente";
            case 'F':
                return "Bebida fría";
            case 'C':
                return "Comida";
            case 'P':
                return "Postre";
            default:
                return "Desconocida";
        }
    }

    public static double calcularSubtotal(double precio, int cantidad) {
        return precio * cantidad;
    }

    public static double aplicarDescuento(double subtotal) {
        if (subtotal > 12000) {
            double descuento = subtotal * 0.10;
            System.out.println("Descuento aplicado: SI");
            System.out.println("Descuento: $" + descuento);
            return subtotal - descuento;
        } else {
            System.out.println("Descuento aplicado: NO");
            return subtotal;
        }
    }

    public static void imprimirDetalle(String categoria, double subtotal, double totalFinal) {
        System.out.println("Categoría: " + categoria);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Total final: $" + totalFinal);
        System.out.println("-----------------------------");
    }
}