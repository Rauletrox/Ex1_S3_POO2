package cl.zunigaindustries.tiendaderopa.controller;

import cl.zunigaindustries.tiendaderopa.model.DiscountManager;
import cl.zunigaindustries.tiendaderopa.view.DescuentoView;

public class DescuentoController {
    private DiscountManager model;
    private DescuentoView view;
    
    public DescuentoController(DiscountManager model, DescuentoView view) {
        this.model = model;
        this.view = view;
    }
    
    public void aplicarDescuento(double precio, double porcentaje) {
        double precioConDescuento = model.aplicacionDescuento(precio, porcentaje);
        view.mostrarDescuento(precio, precioConDescuento, porcentaje);
    }
}