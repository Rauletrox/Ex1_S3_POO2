package cl.zunigaindustries.tiendaderopa;

public class DescuentoFijoDecorador extends Decorador {
    private double descuentoFijo;

    public DescuentoFijoDecorador(Component componente, double descuentoFijo) {
        super(componente);
        this.descuentoFijo = descuentoFijo;
    }

    @Override
    public double aplicarDescuento() {
        double precioBase = componente.aplicarDescuento();
        return Math.max(0, precioBase - descuentoFijo); //De esta forma evito que nos salgan precios negativos
    }
}