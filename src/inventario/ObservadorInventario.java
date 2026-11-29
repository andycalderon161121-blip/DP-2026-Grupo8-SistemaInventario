package inventario;
/**
 * PATRÓN OBSERVER (comportamiento)
 * Rol: OBSERVER.
 * Interfaz que deben implementar los objetos que quieren enterarse
 * de los cambios de stock mediante actualizar().
 */
public interface ObservadorInventario {
    void actualizar(Producto producto, String tipoMovimiento, int cantidad);
}
