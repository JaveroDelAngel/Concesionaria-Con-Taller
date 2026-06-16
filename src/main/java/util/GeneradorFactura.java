package util;

import service.Cliente;
import service.OrdenServicio;
import java.time.LocalDate;

/**
 * Clase utilitaria para generar facturas de mantenimiento.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class GeneradorFactura {
    // ==================== ATRIBUTOS ESTÀTICOS ====================
    
    /** Correlativo interno para numerar facturas */
    private static int correlativo = 1;
    
    // ==================== MÈTODOS ESTÀTICOS ====================
    
    /**
     * Genera una factura para una orden de servicio.
     * 
     * @param orden Orden de servicio completada
     */
    public static void generarFactura(OrdenServicio orden){
        if (orden.getEstado() != enums.EstadoMantenimiento.COMPLETADO){
            System.out.println("No se puede facturar una orden no completada");
            return;
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("            FACTURA DE SERVICIO");
        System.out.println("=".repeat(50));
        System.out.printf("N° Factura: %08d\n", correlativo++);
        System.out.printf("Fecha: %s\n", LocalDate.now());
        System.out.println("-".repeat(50));
        System.out.printf("Cliente: %s\n", orden.getCliente().getNombre());
        System.out.printf("RUT: %s\n", orden.getCliente().getRut());
        System.out.printf("Vehículo: %s\n", orden.getVehiculo().getInfo());
        System.out.printf("Orden: # %d\n", orden.getNumeroOrden());
        System.out.printf("Ingreso: %s\n", orden.getFechaIngreso());
        System.out.printf("Salida: %s\n", orden.getFechaSalida());
        System.out.println("-".repeat(50));
        System.out.printf("Costo estimado: $%,.0f\n", orden.getCostoEstimado());
        System.out.printf("Costo real: $%,.0f\n", orden.getCostoReal());
        System.out.printf("TOTAL A PAGAR: $%,.0f\n", orden.calcularMontoTotal());
        System.out.println("=".repeat(50));
        System.out.println("¡Gracias por preferirnos!");
    }
    
    /**
     * Exporta una factura a PDF (simulación).
     * 
     * @param orden Orden de servicio a facturar
     */
    public static void exportarPDF(OrdenServicio orden){
        System.out.println("Exportando factura a PDF para orden #" + 
                orden.getNumeroOrden() + "..."); // En una implementación real, aquí se generaría el PDF
        System.out.println("PDF generado: factura_" + orden.getNumeroOrden() + ".pdf");
    }
    
    /**
     * Envía la factura por correo electrónico al cliente.
     * 
     * @param cliente Cliente destinatario
     * @param facturaPath Ruta del archivo de factura
     */
    public static void enviarPorEmail(Cliente cliente, String facturaPath){
        System.out.println("Enviando factura a " + cliente.getEmail() + "...");
        System.out.println("Correo enviado con archivo: " + facturaPath);
    }
    
    /**
     * Calcula el IVA de un monto.
     * 
     * @param monto Monto base
     * @return Monto del IVA (%19)
     */
    public static double calcularIVA(double monto){
        return monto * 0.19;
    }
}
// fin de la clase GeneradorFactura