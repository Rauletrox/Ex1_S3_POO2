package cl.zunigaindustries.tiendaderopa;

public class AgregarProductoCommand implements CarritoCommand {
    private Carrito carrito;
    private Producto producto;
    private int cantidad;

    public AgregarProductoCommand(Carrito carrito, Producto producto, int cantidad) {
        this.carrito = carrito;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    @Override
    public void ejecutar() {
        carrito.agregarProducto(producto, cantidad);
    }
}