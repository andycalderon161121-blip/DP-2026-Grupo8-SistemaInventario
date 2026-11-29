package inventario;
/**
 * PATRÓN FACTORY METHOD (creacional)
 * Rol: CREATOR.
 * Declara el método fábrica crearMovimiento(). Cada subclase decide
 * qué tipo de MovimientoStock instanciar, así la ventana no usa if/else.
 */
public abstract class MovimientoFactory {
    public abstract MovimientoStock crearMovimiento();
}
