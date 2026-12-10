import java.util.Scanner;

public class DiaSemana {

    static Scanner sc = new Scanner(System.in);

    public static int LeeAñoValido() {

        int año;

        do {
            System.out.print("Introduce el año (desde 1583): ");
            año = sc.nextInt();
        } while (año < 1583);

        return año;
    }

    public static int LeeMesValido() {

        int mes;

        do {
            System.out.print("Introduce el mes (1-12): ");
            mes = sc.nextInt();
        } while (mes < 1 || mes > 12);

        return mes;
    }

    public static int LeeDiaValido(int a, int m) {

        int dias;

        if (m == 2) {
            if (a % 4 == 0 && (a % 100 != 0 || a % 400 == 0)) {
                dias = 29;
            } else {
                dias = 28;
            }
        } else if (m == 4 || m == 6 || m == 9 || m == 11) {
            dias = 30;
        } else {
            dias = 31;
        }

        int dia;

        do {
            System.out.print("Introduce el dia: ");
            dia = sc.nextInt();
        } while (dia < 1 || dia > dias);

        return dia;
    }

    public static int DiaSemana(int d, int m, int año) {

        int a, b, c;

        if (m == 1 || m == 2) {
            a = m + 10;
            b = (año - 1) % 100;
            c = (año - 1) / 100;
        } else {
            a = m - 2;
            b = año % 100;
            c = año / 100;
        }

        int n = (700 + (26 * a - 2) / 10 + d + b
                + b / 4 + c / 4 - 2 * c) % 7;

        if (n == 0) {
            return 7;
        }

        return n;
    }

    public static String DiaEnLetra(int nDia) {

        switch (nDia) {
            case 1: return "Lunes";
            case 2: return "Martes";
            case 3: return "Miercoles";
            case 4: return "Jueves";
            case 5: return "Viernes";
            case 6: return "Sabado";
            case 7: return "Domingo";
            default: return "Error";
        }
    }

    public static void main(String[] args) {

        int año = LeeAñoValido();
        int mes = LeeMesValido();
        int dia = LeeDiaValido(año, mes);

        int resultado = DiaSemana(dia, mes, año);

        System.out.println("El dia de la semana es: "
                + DiaEnLetra(resultado));
    }
}