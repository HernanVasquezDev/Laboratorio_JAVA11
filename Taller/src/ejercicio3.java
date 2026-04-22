public class ejercicio3 {
    public static void main(String[] args) {
        char[] categorias = {'B', 'F', 'C', 'P'};
        for (char categoria : categorias) { //convertimos el array en una variable con for ya que switch no lee arrays
            int precio = 42500;
            double iva = 0;
            double total;
            String nombreCat = ""; //solamente lo usamos para mejorar la salida y dar contexto de que estas pagando
            double valorIVA = precio * iva;
            total = precio + valorIVA;
            switch (categoria) { //switch no lee  - en esta situacion seria mas sencillo usar un if.
                case 'B':
                    nombreCat = "Bebida caliente";
                    iva = 0.0;
                    break;
                case 'F':
                    nombreCat = "Bebida Fria";
                    iva = 0.05;
                    break;
                case 'C':
                    nombreCat = "Comida";
                    iva = 0.08;
                    break;
                case 'P':
                    nombreCat = "Postre";
                    iva = 0.08;
                    break;
                default:
                    System.out.println("Categoria invalida");
                    return;
            }
            System.out.println("Categoria: " + nombreCat );
            System.out.println("IVA aplicado: " + (iva * 100) + "%");
            System.out.println("valor IVA: " + valorIVA);
            System.out.println("Total a pagar: " + total);

            // B=Bebida caliente, F=Fría, C=Comida P=Postre

        }
    }
}
