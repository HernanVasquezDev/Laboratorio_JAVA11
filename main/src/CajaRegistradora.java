public class CajaRegistradora {
    public static void main(String[] args) {
        int cantidadVendida = 5; /*--> fix here compilacion - correccion de tipo de string a entero */
        double precioUnitario = 4500;
        double total = cantidadVendida * precioUnitario; /*punto y coma - compílacion*/
        boolean aplicaDescuento = (total > 20000);
        if (aplicaDescuento) {   /* expresion no asignacion - logico */
            total = total - (total * 0.10);
        }
        System.out.println("Total: " + total);
    }
}

// distingo los errores uno del otro proque el de compilacion falla durante la ejecucion pero el logico sigue ejecutandose aunque sea redundante o este mal
