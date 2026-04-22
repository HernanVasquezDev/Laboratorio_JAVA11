import java.math.BigDecimal;
public class ejercicio1 {
    public static void main(String[] args) {

        String Producto = "Cafe";
        BigDecimal precio = new BigDecimal("9000.00");
        int stock = 100;
        boolean disponible = true;
        char codigoProducto = 'C';


    }
}

//En este caso según he leido y visto videos de construccion de modulos POS con java es mejor practicar usar BigDecimal ya que nos permite hacer un redondeo preciso, rapido y sin errores, lo cual con int debemos manejar manualmente y podemos tener algun error futuro