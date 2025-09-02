package cl.zunigaindustries.tiendaderopa.model;

import java.util.ArrayList;
import java.util.List;

public class ProductoModel {
    private List<Producto> productos;
    
    public ProductoModel() {
        this.productos = new ArrayList<>();
        // Agregar algunos productos de ejemplo
        productos.add(new Producto("Camiseta", 25990.0, "Ropa"));
        productos.add(new Producto("Pantalón", 45990.0, "Ropa"));
        productos.add(new Producto("Zapatos", 89990.0, "Calzado"));
        productos.add(new Producto("lentes de sol",113990.0,"Accesorios"));
    }
    
    public List<Producto> obtenerTodosLosProductos() {
        return new ArrayList<>(productos);
    }
    
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }
    
    public void eliminarProducto(String nombre) {
        productos.removeIf(p -> p.getNombre().equals(nombre));
    }
    
    public Producto buscarProductoPorNombre(String nombre) {
        for (Producto producto : productos) {
            if (producto.getNombre().equals(nombre)) {
                return producto;
            }
        }
        return null;
    }
}