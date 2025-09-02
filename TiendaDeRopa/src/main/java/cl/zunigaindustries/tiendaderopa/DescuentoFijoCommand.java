package cl.zunigaindustries.tiendaderopa;

public class DescuentoFijoCommand implements Command {
    private double descuento;

    public DescuentoFijoCommand(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public double ejecutar(double precio) {
        return Math.max(0, precio - descuento); // Evita precios negativos
    }
}