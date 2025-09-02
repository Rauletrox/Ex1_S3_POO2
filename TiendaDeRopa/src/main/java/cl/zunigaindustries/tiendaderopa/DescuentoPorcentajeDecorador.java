package cl.zunigaindustries.tiendaderopa;

public class DescuentoPorcentajeDecorador extends Decorador {
    private double porcentaje;

    public DescuentoPorcentajeDecorador(Component componente, double porcentaje) {
        super(componente);
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento() {
        double precioBase = componente.aplicarDescuento();
        return precioBase * (1 - porcentaje);
    }
}