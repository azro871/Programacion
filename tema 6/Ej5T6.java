import java.util.Scanner;

public class DivisoresPrimos {

    public static boolean esPrimo(int num) {

        if (num < 2) return false;

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int divisoresPrimos(int num) {

        int contador = 0;

        for (int i = 2; i <= num; i++) {
            if (num % i == 0 && esPrimo(i)) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un numero: ");
        int num = sc.nextInt();

        System.out.println("Divisores primos: " + divisoresPrimos(num));
    }
}