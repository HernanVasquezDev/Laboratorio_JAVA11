public class ejercicio2 {
    public static void main(String[] args) {

        int totalCompra = 42500;
        boolean TieneDescuento = false; // este boolean nos permite dentro de un if validar y cambiar su estado si el valor es mayor a 30000 cambia a true y aplica la formula para calcular el resultado
        double total;
        double descuento = totalCompra * 0.15; //hacemos la operacion desde aqui y ya luego solo llamamos el descuento si el valor es true.

        if (totalCompra > 30000) {
            TieneDescuento = true; //como la compra es mayor pasamos el operador a true.
            total = totalCompra - descuento; //restamos el valor de la compra al valor del descuento
        } else {
            total = totalCompra; // si la compra no es mayor al valor simplemente imprimos el total
        }
        System.out.printf("Descuento aplicado: " + TieneDescuento);
        System.out.printf("Total a pagar: " + total);
    }
}


