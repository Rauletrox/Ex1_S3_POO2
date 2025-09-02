package cl.zunigaindustries.tiendaderopa.view;

import cl.zunigaindustries.tiendaderopa.model.Producto;
import java.util.List;

/*En este punto agregaré la vista de los productos de la tienda de ropa*/
public class ProductoView {
    public void mostrarProductos(List<Producto> productos) {
        System.out.println("\n=== LISTA DE PRODUCTOS ===");
        for (Producto producto : productos) {
            System.out.println("Nombre del producto: " + producto.getNombre() + 
                             ", Precio: $" + producto.getPrecio() + 
                             ", Categoría del producto: " + producto.getCategoria());
        }
        System.out.println("==========================\n");
    }
}