public class ejercicio7 {
    public static void main(String[] args) {

        int cantidadVendida = 5;
        double precioUnitario = 4500;
        double total = cantidadVendida * precioUnitario;
        boolean aplicaDescuento = false;
        double descuento = total * 0.10;
        if (total > 20000) {
            aplicaDescuento = true;
            total -= descuento;
        }
        System.out.println("Descuento: " + aplicaDescuento);
        System.out.println(cantidadVendida + " x " + precioUnitario + " = " + total);
    }
}

//errores
//public class CajaRegistradora {
//    public static void main(String[] args) {
//        int cantidadVendida = "5"; //esperamos un entero pero asignamos un string
//        double precioUnitario = 4500;
//        double total = cantidadVendida * precioUnitario //no esta cerrado ";"
//        boolean aplicaDescuento = (total > 20000); //esta comparacion deberia ir dentro del if y aplicarle un valor false.
//        if (aplicaDescuento = true) { //el if no esta validando nada solo recibe un valor
//            total = total - (total * 0.10); //podemos simplificarlo en una variable
//        }
//        System.out.println("Total: " + total);
//    }