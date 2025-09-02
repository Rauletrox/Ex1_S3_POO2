package cl.zunigaindustries.tiendaderopa.controller;

import cl.zunigaindustries.tiendaderopa.model.CarritoModel;
import cl.zunigaindustries.tiendaderopa.model.Producto;
import cl.zunigaindustries.tiendaderopa.view.CarritoView;

public class CarritoController {
    private CarritoModel model;
    private CarritoView view;
    
    public CarritoController(CarritoModel model, CarritoView view) {
        this.model = model;
        this.view = view;
    }
    
    public void actualizarVista() {
        view.mostrarCarrito(model.obtenerProductos(), model.calcularTotal());
    }
    
    public void agregarProductoAlCarrito(Producto producto, int cantidad) {
        model.agregarProducto(producto, cantidad);
        actualizarVista();
    }
    
    public void eliminarProductoDelCarrito(Producto producto, int cantidad) {
        model.eliminarProducto(producto, cantidad);
        actualizarVista();
    }
    
    public void vaciarCarrito() {
        model.vaciar();
        actualizarVista();
    }
}