package cl.zunigaindustries.tiendaderopa;

public class Producto implements Component {
    private double precioBase;

    public Producto(double precioBase) {
        this.precioBase = precioBase;
    }

    @Override
    public double aplicarDescuento() {
        return precioBase; // Sin descuento por defecto
    }
}