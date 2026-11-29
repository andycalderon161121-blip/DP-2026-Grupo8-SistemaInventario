package inventario;
/**
 * PATRÓN FACTORY METHOD (creacional)
 * Rol: PRODUCT.
 * Interfaz común de los movimientos que crean las fábricas.
 * Inventario trabaja con esta abstracción, no con clases concretas.
 */
public interface MovimientoStock {
    void ejecutar(Producto producto, int cantidad);
    String getTipo();
}
