import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tienda tienda = new Tienda();


        tienda.registrarProducto("Mayonesa", 25.0, 50);
        tienda.registrarProducto("Cajeta", 30.5, 20);
        tienda.registrarProducto("Tostadas", 18.0, 35);

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Elige una opción: ");

            switch (opcion) {
                case 1 -> registrarProducto(sc, tienda);
                case 2 -> listarProductos(tienda);
                case 3 -> venderProducto(sc, tienda);
                case 4 -> mostrarTotalVentas(tienda);
                case 5 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }

            if (opcion != 5) {
                System.out.println("\nPresiona ENTER para continuar...");
                sc.nextLine();
            }
        } while (opcion != 5); // <-- condición del "do-while"

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n///////// MENÚ TIENDA /////////");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Vender");
        System.out.println("4. Ver total de ventas");
        System.out.println("5. Salir");
        System.out.println("////////////////////////////////" +
                "\n");
    }

    private static void registrarProducto(Scanner sc, Tienda tienda) {
        System.out.println("\n-- Registrar producto --");
        String nombre = leerNoVacio(sc, "Nombre: ");
        double precio = leerDoublePositivo(sc, "Precio: ");
        int cantidad = leerEnteroNoNegativo(sc, "Cantidad en stock: ");

        tienda.registrarProducto(nombre, precio, cantidad);
        System.out.println("Producto registrado correctamente.");
    }

    private static void listarProductos(Tienda tienda) {
        System.out.println("\n-- Catálogo --");
        if (tienda.getCatalogo().isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        // "for-each" para imprimir todos los productos
        for (Producto Entrada1 : tienda.getCatalogo()) {
            System.out.println(Entrada1);
        }
    }

    private static void venderProducto(Scanner sc, Tienda tienda) {
        System.out.println("\n-- Vender --");
        if (tienda.getCatalogo().isEmpty()) {
            System.out.println("No hay productos para vender.");
            return;
        }

        listarProductos(tienda);
        int id = leerEntero(sc, "ID del producto a vender: ");
        int cantidad = leerEntero(sc, "Cantidad: ");

        try {
            // Detalle de la venta
            Producto Entrada1 = tienda.buscarPorId(id);
            if (Entrada1 == null) {
                System.out.println("Producto no encontrado.");
                return;
            }

            double subtotal = Entrada1.getPrecio() * cantidad;
            double descuento = tienda.calcularDescuento(subtotal);

            // Confirmación simple usando while para validar entrada S/N
            System.out.printf("Subtotal: $%.2f | Descuento: $%.2f | Total: $%.2f\n",
                    subtotal, descuento, (subtotal - descuento));

            String confirma;
            while (true) { // <-- uso de "while" para validar S/N
                System.out.print("¿Confirmar venta? (S/N): ");
                confirma = sc.nextLine().trim().toUpperCase();
                if (confirma.equals("S") || confirma.equals("N")) break;
                System.out.println("Opción inválida. Escribe S o N.");
            }

            if (confirma.equals("S")) {
                double total = tienda.vender(id, cantidad);
                System.out.printf("Venta realizada. Total cobrado: $%.2f\n", total);
            } else {
                System.out.println("Venta cancelada.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Error en la venta: " + ex.getMessage());
        }
    }

    private static void mostrarTotalVentas(Tienda tienda) {
        System.out.println("\n-- Total de Ventas --");
        System.out.printf("Total acumulado: $%.2f\n", tienda.getTotalVentas());
    }

    // ===================== Utilidades de lectura/validación =====================

    private static int leerEntero(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }

    private static int leerEnteroNoNegativo(Scanner sc, String Error) {
        int neg;
        while (true) {
            neg = leerEntero(sc, Error);
            if (neg >= 0) return neg;
            System.out.println("Debe ser 0 o positivo.");
        }
    }

    private static double leerDoublePositivo(Scanner sc, String Error) {
        while (true) {
            try {
                System.out.print(Error);
                String Pos = sc.nextLine().trim().replace(",", ".");
                double d = Double.parseDouble(Pos);
                if (d > 0) return d;
                System.out.println("Debe ser mayor que 0.");
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número decimal válido.");
            }
        }
    }

    private static String leerNoVacio(Scanner sc, String Error) {
        String VS;
        do {
            System.out.print(Error);
            VS = sc.nextLine().trim();
            if (VS.isEmpty()) System.out.println("No puede estar vacío.");
        } while (VS.isEmpty());
        return VS;
    }
}
