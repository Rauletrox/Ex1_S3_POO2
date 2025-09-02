package cl.zunigaindustries.tiendaderopa;

public class EliminarProductoCommand implements CarritoCommand {
    private Carrito carrito;
    private Producto producto;
    private int cantidad;

    public EliminarProductoCommand(Carrito carrito, Producto producto, int cantidad) {
        this.carrito = carrito;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    @Override
    public void ejecutar() {
        carrito.eliminarProducto(producto, cantidad);
    }
}