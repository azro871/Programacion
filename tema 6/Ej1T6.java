import java.util.Scanner;

public class BibliotecaMatematica {

    static Scanner sc = new Scanner(System.in);

    public static boolean esCapicua(int num) {
        return num == voltea(num);
    }

    public static int potencia(int base, int exponente) {
        int resultado = 1;

        for (int i = 1; i <= exponente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    public static int digitos(int num) {
        int contador = 0;
        num = Math.abs(num);

        if (num == 0) return 1;

        while (num > 0) {
            contador++;
            num /= 10;
        }
        return contador;
    }

    public static int voltea(int num) {
        int resultado = 0;

        while (num > 0) {
            resultado = resultado * 10 + num % 10;
            num /= 10;
        }
        return resultado;
    }

    public static int quitaPorDetras(int num, int n) {
        return num / potencia(10, n);
    }

    public static int pegaPorDelante(int num, int digito) {
        return digito * potencia(10, digitos(num)) + num;
    }

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Es capicua");
            System.out.println("2. Potencia");
            System.out.println("3. Digitos");
            System.out.println("4. Voltea");
            System.out.println("5. Quita por detras");
            System.out.println("6. Pega por delante");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Introduce un numero: ");
                    int num1 = sc.nextInt();
                    System.out.println(esCapicua(num1));
                    break;

                case 2:
                    System.out.print("Base: ");
                    int base = sc.nextInt();
                    System.out.print("Exponente: ");
                    int exp = sc.nextInt();
                    System.out.println(potencia(base, exp));
                    break;

                case 3:
                    System.out.print("Introduce un numero: ");
                    int num2 = sc.nextInt();
                    System.out.println(digitos(num2));
                    break;

                case 4:
                    System.out.print("Introduce un numero: ");
                    int num3 = sc.nextInt();
                    System.out.println(voltea(num3));
                    break;

                case 5:
                    System.out.print("Introduce un numero: ");
                    int num4 = sc.nextInt();
                    System.out.print("Cuantos digitos quieres quitar: ");
                    int n = sc.nextInt();
                    System.out.println(quitaPorDetras(num4, n));
                    break;

                case 6:
                    System.out.print("Introduce un numero: ");
                    int num5 = sc.nextInt();
                    System.out.print("Introduce el digito: ");
                    int d = sc.nextInt();
                    System.out.println(pegaPorDelante(num5, d));
                    break;

                case 0:
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 0);
    }
}