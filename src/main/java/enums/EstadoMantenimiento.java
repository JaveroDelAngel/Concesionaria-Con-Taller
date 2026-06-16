package enums;

/**
 * Enumeración que representa los estados posibles de una orden de mantenimiento.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public enum EstadoMantenimiento {
    /** Orden creada, vehículo aún no ingresado al taller */
    PENDIENTE,
    /** Vehículo en reparación */
    EN_PROCESO,
    /** Mantenimiento completado, vehículo listo para entrega */
    COMPLETADO,
    /** Orden cancelada por el cliente o por el taller */
    CANCELADO
}
// fin de la clase EstadoMantenimiento
