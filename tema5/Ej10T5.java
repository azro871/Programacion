import java.util.Scanner;

public class ContarCifras {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número positivo:");
        int numero = sc.nextInt();

        int cifras = 0;

        while (numero > 0) {
            numero = numero / 10;
            cifras++;
        }

        System.out.println("Tiene " + cifras + " cifras");

        sc.close();
    }
}