package cl.zunigaindustries.tiendaderopa;

public abstract class Decorador implements Component {
    protected Component componente;

    public Decorador(Component componente) {
        this.componente = componente;
    }

    @Override
    public double aplicarDescuento() {
        return componente.aplicarDescuento();
    }
}