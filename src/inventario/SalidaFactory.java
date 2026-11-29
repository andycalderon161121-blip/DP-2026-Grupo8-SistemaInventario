package inventario;

/**
 * PATRÓN FACTORY METHOD (creacional)
 * Rol: CONCRETE CREATOR.
 * Implementa crearMovimiento() devolviendo una SalidaStock.
 */
public class SalidaFactory extends MovimientoFactory {
    @Override
    public MovimientoStock crearMovimiento() {
        return new SalidaStock();
    }
}
