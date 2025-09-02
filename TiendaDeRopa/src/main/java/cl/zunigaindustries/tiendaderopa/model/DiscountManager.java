package cl.zunigaindustries.tiendaderopa.model;

import cl.zunigaindustries.tiendaderopa.Component;
import cl.zunigaindustries.tiendaderopa.Producto;
import cl.zunigaindustries.tiendaderopa.DescuentoPorcentajeDecorador;

public class DiscountManager {
    private static DiscountManager instance;

    private DiscountManager() {
        System.out.println("Se ha creado una instancia para gestionar el descuento");
    }

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    public double aplicacionDescuento(double precio, double porcentaje) {
        Component producto = new cl.zunigaindustries.tiendaderopa.Producto(precio);
        Component decorador = new DescuentoPorcentajeDecorador(producto, porcentaje);
        return decorador.aplicarDescuento();
    }
}