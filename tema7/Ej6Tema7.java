import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.println("Introduce un número:");
            numeros[i] = sc.nextInt();
        }

        System.out.println("Números en orden inverso:");

        for (int i = 9; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }
}