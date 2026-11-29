package inventario;
/**
 * PATRÓN FACTORY METHOD (creacional)
 * Rol: CONCRETE CREATOR.
 * Implementa crearMovimiento() devolviendo una EntradaStock.
 */
public class EntradaFactory extends MovimientoFactory {
    @Override
    public MovimientoStock crearMovimiento() {
        return new EntradaStock();
    }
}
