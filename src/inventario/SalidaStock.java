package inventario;
/**
 * PATRÓN FACTORY METHOD (creacional)
 * Rol: CONCRETE PRODUCT.
 * Movimiento que disminuye el stock. Lo crea SalidaFactory.
 */
public class SalidaStock implements MovimientoStock {
    @Override
    public void ejecutar(Producto producto, int cantidad) {
        producto.disminuirStock(cantidad);
    }

    @Override
    public String getTipo() {
        return "Salida";
    }
}
