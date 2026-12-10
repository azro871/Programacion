import java.util.Scanner;

public class Ej13T7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int[] dobles = new int[5];
        int[] resultado = new int[10];

        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = sc.nextInt();

            dobles[i] = numeros[i] * 2;

            resultado[i] = numeros[i];
            resultado[i + 5] = dobles[i];
        }

        for (int i = 0; i < 9; i++) {
            for (int j = i + 1; j < 10; j++) {

                if (resultado[i] > resultado[j]) {
                    int aux = resultado[i];
                    resultado[i] = resultado[j];
                    resultado[j] = aux;
                }
            }
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(resultado[i]);
        }
    }
}