public class MaximoTres {

    public static int maximo(int a, int b, int c) {

        if (a >= b && a >= c) {
            return a;
        } else if (b >= c) {
            return b;
        } else {
            return c;
        }
    }

    public static void main(String[] args) {
        System.out.println(maximo(8, 5, 10));
    }
}