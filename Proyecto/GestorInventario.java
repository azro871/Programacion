
import java.util.Scanner;

public class GestorInventario {

    // Constantes del programa
    public static final int MAX_PRODUCTOS = 10;
    public static final int STOCK_MINIMO = 5;

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Arrays para guardar los nombres y las cantidades
        String[] productos = new String[MAX_PRODUCTOS];
        int[] cantidades = new int[MAX_PRODUCTOS];

        int contador = 0;
        int opcion = 0;

        // Menu principal
        while (opcion != 6) {

            mostrarMenu();

            System.out.print("Elige una opcion: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    contador = anadirProducto(productos, cantidades,
                            contador, teclado);
                    break;

                case 2:
                    mostrarProductos(productos, cantidades, contador);
                    break;

                case 3:
                    buscarProducto(productos, cantidades,
                            contador, teclado);
                    break;

                case 4:
                    modificarCantidad(productos, cantidades,
                            contador, teclado);
                    break;

                case 5:
                    mostrarStockBajo(productos, cantidades, contador);
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        }

        teclado.close();
    }

    // Muestra las opciones del menu
    public static void mostrarMenu() {

        System.out.println();
        System.out.println("===== GESTOR DE INVENTARIO =====");
        System.out.println("1. Anadir producto");
        System.out.println("2. Mostrar productos");
        System.out.println("3. Buscar producto");
        System.out.println("4. Modificar cantidad");
        System.out.println("5. Mostrar productos con poco stock");
        System.out.println("6. Salir");
    }

    // Anade un producto al inventario
    public static int anadirProducto(String[] productos,
            int[] cantidades, int contador, Scanner teclado) {

        if (contador < MAX_PRODUCTOS) {

            System.out.print("Introduce el nombre del producto: ");
            String nombre = teclado.nextLine();

            int posicion = buscarPosicion(productos, nombre, contador);

            if (posicion == -1) {

                System.out.print("Introduce la cantidad disponible: ");
                int cantidad = teclado.nextInt();
                teclado.nextLine();

                if (cantidad >= 0) {

                    productos[contador] = nombre;
                    cantidades[contador] = cantidad;

                    contador++;

                    System.out.println("Producto anadido correctamente.");

                } else {

                    System.out.println("La cantidad no puede ser negativa.");
                }

            } else {

                System.out.println("Este producto ya existe.");
            }

        } else {

            System.out.println("El inventario esta lleno.");
        }

        return contador;
    }

    // Muestra todos los productos
    public static void mostrarProductos(String[] productos,
            int[] cantidades, int contador) {

        if (contador == 0) {

            System.out.println("No hay productos en el inventario.");

        } else {

            System.out.println("===== LISTA DE PRODUCTOS =====");

            for (int i = 0; i < contador; i++) {

                System.out.println("Producto: " + productos[i]
                        + " | Cantidad: " + cantidades[i]);
            }
        }
    }

    // Busca un producto por su nombre
    public static void buscarProducto(String[] productos,
            int[] cantidades, int contador, Scanner teclado) {

        System.out.print("Introduce el nombre del producto: ");
        String nombre = teclado.nextLine();

        int posicion = buscarPosicion(productos, nombre, contador);

        if (posicion != -1) {

            System.out.println("Producto encontrado: " + productos[posicion]);
            System.out.println("Cantidad disponible: " + cantidades[posicion]);

        } else {

            System.out.println("El producto no existe.");
        }
    }

    // Busca la posicion de un producto en el array
    public static int buscarPosicion(String[] productos,
            String nombre, int contador) {

        int posicion = -1;

        for (int i = 0; i < contador; i++) {

            if (productos[i].equals(nombre)) {

                posicion = i;
                break;
            }
        }

        return posicion;
    }

    // Modifica la cantidad de un producto
    public static void modificarCantidad(String[] productos,
            int[] cantidades, int contador, Scanner teclado) {

        System.out.print("Introduce el nombre del producto: ");
        String nombre = teclado.nextLine();

        int posicion = buscarPosicion(productos, nombre, contador);

        if (posicion != -1) {

            System.out.print("Introduce la nueva cantidad: ");
            int nuevaCantidad = teclado.nextInt();
            teclado.nextLine();

            if (nuevaCantidad >= 0) {

                cantidades[posicion] = nuevaCantidad;

                System.out.println("Cantidad modificada correctamente.");

            } else {

                System.out.println("La cantidad no puede ser negativa.");
            }

        } else {

            System.out.println("El producto no existe.");
        }
    }

    // Muestra los productos con poco stock
    public static void mostrarStockBajo(String[] productos,
            int[] cantidades, int contador) {

        boolean encontrado = false;

        System.out.println("===== PRODUCTOS CON POCO STOCK =====");

        for (int i = 0; i < contador; i++) {

            if (cantidades[i] < STOCK_MINIMO) {

                System.out.println(productos[i]
                        + " | Cantidad: " + cantidades[i]);

                encontrado = true;
            }
        }

        if (encontrado == false) {

            System.out.println("No hay productos con poco stock.");
        }
    }
}
