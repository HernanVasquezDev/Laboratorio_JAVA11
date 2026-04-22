import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Ejercicio 1");
        //Porque son decimales no enteros los precios y lo que sucederia es un error de compilacion por el tipo mal declarado
        String nombre_producto = "banano";
        double precio = 2.33;
        int cantidad = 10;
        boolean disponible_hoy = true;
        char codigo = 'a';

        System.out.println(String.format("Nombre del Producto: %s", nombre_producto));
        System.out.println(String.format("Precio Unitario: $%.2f", precio));
        System.out.println(String.format("Cantidad en Inventario: %d", cantidad));
        System.out.println(String.format("¿Está disponible hoy?: %b", disponible_hoy));
        System.out.println(String.format("Código del Producto: %c", codigo));

        System.out.println("Ejercicio 2");
        // Boolean
        double subtotal = 42500;
        double procentaje_descuento = 0;
        if (subtotal > 30000) {
            procentaje_descuento = 0.15;
        }
        double descuento = subtotal * procentaje_descuento;
        double total = subtotal - descuento;
        System.out.printf("Total: $%.2f", total);
        System.out.printf("¿Tiene descuento?: %s", procentaje_descuento > 0);

        System.out.println("Ejercicio 3");
        // Cuando la variable a evaluar no es un array es mejor usar swicth case en luagr de if-else
        char categoria = 'F';

        String descripcion;
        double iva;

        switch (categoria) {
            case 'B':
                descripcion = "Bebida caliente";
                iva = 0.0;
                break;
            case 'F':
                descripcion = "Bebida fría";
                iva = 0.05;
                break;
            case 'C':
                descripcion = "Comida";
                iva = 0.08;
                break;
            case 'P':
                descripcion = "Postre";
                iva = 0.08;
                break;
            default:
                descripcion = "Categoría no reconocida";
                iva = 0.0;
        }

        System.out.println("Categoría: " + descripcion);
        System.out.println(String.format("IVA: %.0f%%", iva * 100));

        System.out.println("Ejercicio 4");
        // Queda ejecutandose infinitamente, para evitarlo podriamos usar un break
        int stock = 50;
        Random rand = new Random();
        int i = 0;
        while (stock > 10) {
            int pedido = rand.nextInt(3) + 1;
            stock -= pedido;
            System.out.println(String.format("Nuevo stock: %d", stock));
            i++;
        }
        System.out.println("Ejercicio 5");
        // Porque necesito verificar el monto digitado antes para saber si vuelve a pedir que se inserte uno nuevo o finalizo
        double monto;
        int intento = 0;
        do {
            if (intento == 0) {
                monto = -50;
            } else {
                monto = 100;
            }
            System.out.println("Monto ingresado: " + monto);
            if (monto <= 0) {
                System.out.println("Inserte un monto válido");
            }
            intento++;
        } while (monto <= 0);

        System.out.println("Monto de apertura aceptado: " + monto);

        System.out.println("Ejercicio 6");
        // El for loop es más practico porque puedo recorrer el array completo sin usar condicionales, ademas, la legibilidad es mas sencilla
        String[] productos = {"Café americano", "Capuchino", "Jugo de naranja", "Tostada",
                "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};
        double total_precios = 0;
        System.out.println("MENU");
        for (int producto = 0; producto < productos.length; producto++) {
            System.out.println(String.format("%d. %s: $%.2f", producto + 1, productos[producto], precios[producto]));
            total_precios += precios[producto];
        }
        System.out.println(String.format("Promedio precios: %.2f", total_precios/productos.length));

    }
}