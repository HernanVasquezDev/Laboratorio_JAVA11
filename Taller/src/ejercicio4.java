public class ejercicio4 {

    public static void main(String[] args) {
        double monto;
        int intento = 0;

        do {
            if(intento == 0){
                monto = -500000;
            } else {
                monto = 1000000;
            }

            System.out.println("Intento: " + (intento + 1) + ": $" + monto);

            if (monto <= 0){
                System.out.println("Monto invalido. Debe ser mayor a 0");
            }

            intento ++;

        } while (monto <= 0);

        System.out.printf("Caja abierta con: $" + monto);
    }
}
//do while nos permite primero ejecutar las acciones al menos una vez antes del ciclo y ya el ciclo se encarga del bucle hasta obtener el resultado esperado
//el for nos permite una captura mas estrica la cantidad de veces que deseamos iterar sobre los elementos ademas es un poco mas legible ya que se.