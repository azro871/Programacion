import java.util.Scanner;

public class SumarNumeros {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;
        int suma = 0;

        do {
            System.out.println("Introduce un número:");
            numero = sc.nextInt();

            suma = suma + numero;

        } while (numero != 0);

        System.out.println("La suma es: " + suma);

        sc.close();
    }
}