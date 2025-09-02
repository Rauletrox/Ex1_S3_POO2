package cl.zunigaindustries.tiendaderopa.view;

import cl.zunigaindustries.tiendaderopa.model.Producto;
import java.util.Map;

public class CarritoView {
    public void mostrarCarrito(Map<Producto, Integer> productos, double total) {
        System.out.println("\n=== CARRITO DE COMPRAS ===");
        if (productos.isEmpty()) {
            System.out.println("El carrito está vacío.");
        } else {
            for (Map.Entry<Producto, Integer> entry : productos.entrySet()) {
                Producto producto = entry.getKey();
                int cantidad = entry.getValue();
                System.out.println("Nombre del producto: " + producto.getNombre() + 
                                 ", Cantidad: " + cantidad + 
                                 ", Subtotal: $" + (producto.getPrecio() * cantidad));
            }
            System.out.println("TOTAL: $" + total);
        }
        System.out.println("==========================\n");
    }
}