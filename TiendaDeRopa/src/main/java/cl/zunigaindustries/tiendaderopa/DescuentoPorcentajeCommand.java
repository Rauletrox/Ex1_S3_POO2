package cl.zunigaindustries.tiendaderopa;

public class DescuentoPorcentajeCommand implements Command {
    private double porcentaje;

    public DescuentoPorcentajeCommand(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    @Override
    public double ejecutar(double precio) {
        return precio * (1 - porcentaje);
    }
}