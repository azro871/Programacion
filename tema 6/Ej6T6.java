import java.util.Scanner;

public class NumerosAmigos {

    public static int sumaDivisores(int num) {

        int suma = 0;

        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                suma += i;
            }
        }

        return suma;
    }

    public static boolean sonAmigos(int a, int b) {

        return sumaDivisores(a) == b &&
               sumaDivisores(b) == a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el primer numero: ");
        int a = sc.nextInt();

        System.out.print("Introduce el segundo numero: ");
        int b = sc.nextInt();

        if (sonAmigos(a, b)) {
            System.out.println("Son amigos");
        } else {
            System.out.println("No son amigos");
        }
    }
}