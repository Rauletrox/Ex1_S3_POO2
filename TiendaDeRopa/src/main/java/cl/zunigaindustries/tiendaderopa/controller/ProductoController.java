package cl.zunigaindustries.tiendaderopa.controller;

import cl.zunigaindustries.tiendaderopa.model.Producto;
import cl.zunigaindustries.tiendaderopa.model.ProductoModel;
import cl.zunigaindustries.tiendaderopa.view.ProductoView;
import java.util.List;

public class ProductoController {
    private ProductoModel model;
    private ProductoView view;
    
    public ProductoController(ProductoModel model, ProductoView view) {
        this.model = model;
        this.view = view;
    }
    
    public void actualizarVista() {
        view.mostrarProductos(model.obtenerTodosLosProductos());
    }
    
    public void agregarProducto(Producto producto) {
        model.agregarProducto(producto);
        actualizarVista();
    }
    
    public void eliminarProducto(String nombre) {
        model.eliminarProducto(nombre);
        actualizarVista();
    }
    
    public List<Producto> obtenerProductos() {
        return model.obtenerTodosLosProductos();
    }
    
    public Producto buscarProductoPorNombre(String nombre) {
        return model.buscarProductoPorNombre(nombre);
    }
}