package cl.zunigaindustries.tiendaderopa;

import cl.zunigaindustries.tiendaderopa.controller.CarritoController;
import cl.zunigaindustries.tiendaderopa.controller.DescuentoController;
import cl.zunigaindustries.tiendaderopa.controller.ProductoController;
import cl.zunigaindustries.tiendaderopa.model.CarritoModel;
import cl.zunigaindustries.tiendaderopa.model.DiscountManager;
import cl.zunigaindustries.tiendaderopa.model.Producto;
import cl.zunigaindustries.tiendaderopa.model.ProductoModel;
import cl.zunigaindustries.tiendaderopa.view.CarritoView;
import cl.zunigaindustries.tiendaderopa.view.DescuentoView;
import cl.zunigaindustries.tiendaderopa.view.ProductoView;

public class TiendaDeRopa {
    public static void main(String[] args) {
        

        /*En este punto se realza la iniciación de los modelos*/
        ProductoModel productoModel = new ProductoModel();
        CarritoModel carritoModel = new CarritoModel();
        DiscountManager discountManager = DiscountManager.getInstance();
        
        
        /*Aquí se va a realizar la inicialización de las vistas*/
        ProductoView productoView = new ProductoView();
        CarritoView carritoView = new CarritoView();
        DescuentoView descuentoView = new DescuentoView();
        
        /*Aquí se realizará la inicialización de los controladores*/
        ProductoController productoController = new ProductoController(productoModel, productoView);
        CarritoController carritoController = new CarritoController(carritoModel, carritoView);
        DescuentoController descuentoController = new DescuentoController(discountManager, descuentoView);
        
        /* En este punto mostraremos los productos*/
        productoController.actualizarVista();
        
        /* En este apartado aplicamos un controlador de descuento a un producto
        siendo el primer valor el equivalente al valor de un producto y el segundo valor
        corresponde al porcentaje de descuento que se aplica. en este caso es de un 10%, por 
        esa razón es 0.1, aunque podría ser del valor que nosotros le indiquemos*/
        descuentoController.aplicarDescuento(10990.0, 0.1);
        
        /*Aquí creo un objeto de producto que va a buscar al producto con el 
        nombre que yo quisiera mostrar*/
        
        Producto camiseta = productoModel.buscarProductoPorNombre("Camiseta");
        Producto pantalon = productoModel.buscarProductoPorNombre("Pantalón");
        
        if (camiseta != null) {
            carritoController.agregarProductoAlCarrito(camiseta, 2);
        }
        
        if (pantalon != null) {
            carritoController.agregarProductoAlCarrito(pantalon, 1);
        }
        
        /* En este apartado mostramos una vista actualizada del carrito*/
        carritoController.actualizarVista();
    }
}