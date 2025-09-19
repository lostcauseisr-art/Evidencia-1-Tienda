import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Tienda {
    private final List<Producto> catalogo = new ArrayList<>();
    private double totalVentas = 0.0;

    public void registrarProducto(String nombre, double precio, int cantidad) {
        catalogo.add(new Producto(nombre, precio, cantidad));
    }

    public List<Producto> getCatalogo() {
        return catalogo;
    }

    public Producto buscarPorId(int id) {
        for (Producto p : catalogo) { // <-- uso de "for"
            if (p.getId() == id) return p;
        }
        return null;
    }

    public double vender(int idProducto, int cantidad) {
        Producto Entrada1 = buscarPorId(idProducto);
        if (Entrada1 == null) {
            throw new IllegalArgumentException("No existe un producto con ese ID.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        if (!Entrada1.disminuirStock(cantidad)) {
            throw new IllegalArgumentException("Stock insuficiente.");
        }

        double subtotal = Entrada1.getPrecio() * cantidad;
        double descuento = calcularDescuento(subtotal);
        double total = subtotal - descuento;

        totalVentas += total;
        return total;
    }

    public double getTotalVentas() {
        return totalVentas;
    }

    /**
     * Reglas de descuento:
     * >= 2000 -> 15%
     * >= 1000 -> 10%
     * >= 500  -> 5%
     * else 0%
     */
    public double calcularDescuento(double subtotal) {
        double porcentaje = 0.0;
        if (subtotal >= 2000) {
            porcentaje = 0.15;
        } else if (subtotal >= 1000) {
            porcentaje = 0.10;
        } else if (subtotal >= 500) {
            porcentaje = 0.05;
        }
        return subtotal * porcentaje;
    }
}

