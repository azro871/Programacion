import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        int suma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = sc.nextInt();
            suma += numeros[i];
        }

        double media = suma / 10.0;

        System.out.println("La media es: " + media);
    }
}