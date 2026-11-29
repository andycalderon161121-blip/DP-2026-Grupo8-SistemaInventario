package inventario;
/**
 * PATRÓN FACTORY METHOD (creacional)
 * Rol: CONCRETE PRODUCT.
 * Movimiento que aumenta el stock. Lo crea EntradaFactory.
 */
public class EntradaStock implements MovimientoStock {
    @Override
    public void ejecutar(Producto producto, int cantidad) {
        producto.aumentarStock(cantidad);
    }

    @Override
    public String getTipo() {
        return "Entrada";
    }
}
