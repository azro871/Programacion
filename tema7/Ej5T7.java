public class Ejercicio5 {

    public static boolean esPrimo(int num) {

        if (num < 2) {
            return false;
        }

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] numeros = new int[100];
        int contador = 0;

        for (int i = 1; i <= 100; i++) {
            if (esPrimo(i)) {
                numeros[contador] = i;
                contador++;
            }
        }

        for (int i = 0; i < contador; i++) {
            System.out.println(numeros[i]);
        }
    }
}