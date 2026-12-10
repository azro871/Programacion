import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        int suma = 0;
        int resta;
        int multiplicacion = 1;
        double division;

        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = sc.nextInt();
        }

        resta = numeros[0];
        division = numeros[0];

        for (int i = 0; i < 10; i++) {
            suma += numeros[i];
            multiplicacion *= numeros[i];

            if (i > 0) {
                resta -= numeros[i];

                if (numeros[i] == 0) {
                    division = Double.NaN;
                } else if (!Double.isNaN(division)) {
                    division /= numeros[i];
                }
            }
        }

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
    }
}import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        int suma = 0;
        int resta;
        int multiplicacion = 1;
        double division;

        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = sc.nextInt();
        }

        resta = numeros[0];
        division = numeros[0];

        for (int i = 0; i < 10; i++) {
            suma += numeros[i];
            multiplicacion *= numeros[i];

            if (i > 0) {
                resta -= numeros[i];

                if (numeros[i] == 0) {
                    division = Double.NaN;
                } else if (!Double.isNaN(division)) {
                    division /= numeros[i];
                }
            }
        }

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
    }
}