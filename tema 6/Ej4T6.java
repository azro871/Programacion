import java.util.Scanner;

public class Cilindro {

    public static void volumen(double radio, double altura) {
        double resultado = Math.PI * radio * radio * altura;

        System.out.println("El volumen es: " + resultado);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el radio: ");
        double radio = sc.nextDouble();

        System.out.print("Introduce la altura: ");
        double altura = sc.nextDouble();

        volumen(radio, altura);
    }
}