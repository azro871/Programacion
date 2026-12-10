import java.util.Scanner;

public class Ej15T7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[20];
        boolean encontrado = false;

        for (int i = 0; i < 20; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("Que numero quieres buscar: ");
        int buscar = sc.nextInt();

        for (int i = 0; i < 20; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
            }
        }

        if (encontrado) {
            System.out.println("El numero existe en el array");
        } else {
            System.out.println("El numero no existe");
        }
    }
}