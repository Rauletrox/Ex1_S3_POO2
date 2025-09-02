package cl.zunigaindustries.tiendaderopa;

import java.util.HashMap;
import java.util.Map;

public class Carrito {
    private Map<Producto, Integer> productos = new HashMap<>();

    public void agregarProducto(Producto producto, int cantidad) {
        productos.put(producto, productos.getOrDefault(producto, 0) + cantidad);
    }

    public void eliminarProducto(Producto producto, int cantidad) {
        int cantidadActual = productos.getOrDefault(producto, 0);
        if (cantidadActual <= cantidad) {
            productos.remove(producto);
        } else {
            productos.put(producto, cantidadActual - cantidad);
        }
    }

    public double calcularTotal() {
        return productos.entrySet().stream()
                .mapToDouble(entry -> entry.getKey().aplicarDescuento() * entry.getValue())
                .sum();
    }
}