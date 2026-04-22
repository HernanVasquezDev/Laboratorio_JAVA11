public class ejercicio6 {
    public static void main(String[] args) {
        String[] productos = {"Café americano", "Capuchino", "Jugo de naranja", "Tostada",
                "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};
        double suma = 0;

        System.out.println("Menu del dia: ");

        for (int i = 0; i < productos.length; i++) {
            System.out.println((i + 1) + ". " + productos[i] + " - $" + precios[i]);
            suma += precios[i];
        }

        double promedio = suma / precios.length;

        System.out.println("Precio promedio: $" + promedio);
    }
}
//usamos for porque conocemos la cantidad de elementos que vamos a iterar podemos tener un control completo del recorrido del array
//tiene un recorrido establecido en un solo lugar, establecemos un inicio, la condicion y incremento
//while es mas propenso en este caso a fallos y ademas debe tener un contador para validar la cantidad de recorridos no necesitamos que
//nuestro array sea infinito solo que recorra las listas y formatee los datos esperados.