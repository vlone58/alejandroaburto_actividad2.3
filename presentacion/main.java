import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> inventario = new ArrayList<>();

        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENÚ DE INVENTARIO ---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine();
                    System.out.print("Stock inicial: ");
                    int stock = sc.nextInt();
                    inventario.add(new Producto(nombre, stock));
                    System.out.println(" Producto agregado correctamente.");
                    break;

                case 2:
                    System.out.println("\n Inventario actual:");
                    for (Producto p : inventario) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    salir = true;
                    System.out.println(" Saliendo del sistema...");
                    break;

                default:
                    System.out.println(" Opción no válida.");
            }
        }

        sc.close();
    }
}

// Clase Producto
class Producto {
    private String nombre;
    private int stock;

    public Producto(String nombre, int stock) {
        this.nombre = nombre;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return nombre + " - Stock: " + stock;
    }

    
}
