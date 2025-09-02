package cl.zunigaindustries.tiendaderopa.view;

public class DescuentoView {
    public void mostrarDescuento(double precioOriginal, double precioConDescuento, double porcentaje) {
        System.out.println("\n=== APLICACIÓN DE DESCUENTO ===");
        System.out.println("Precio original: $" + precioOriginal);
        System.out.println("Descuento aplicado: " + (porcentaje * 100) + "%");
        System.out.println("Precio con descuento: $" + precioConDescuento);
        System.out.println("Ahorro: $" + (precioOriginal - precioConDescuento));
        System.out.println("===============================\n");
    }
}