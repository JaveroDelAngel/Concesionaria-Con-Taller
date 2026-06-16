package service;

import model.Vehiculo;
import enums.EstadoMantenimiento;
import java.time.LocalDate;

/**
 * Clase que representa una orden de servicio para mantenimiento de vehículos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class OrdenServicio {
    
    // ==================== ATRIBUTOS ====================
    
    /** Número único de la orden */
    private int numeroOrden;
    
    /** Fecha de ingreso al taller */
    private LocalDate fechaIngreso;
    
    /** Fecha de salida del taller */
    private LocalDate fechaSalida;
    
    /** Estado actual del mantenimiento */
    private EstadoMantenimiento estado;
    
    /** Diagnóstico del problema */
    private String diagnostico;
    
    /** Costo estimado del mantenimiento */
    private double costoEstimado;
    
    /** Costo real del mantenimiento*/
    private double costoReal;
    
    /** Vehículo a reparar */
    private Vehiculo vehiculo;
    
    /** Cliente dueño del vehículo*/
    private Cliente cliente;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase OrdenServicio.
     * 
     * @param numeroOrden Número único de la orden
     * @param vehiculo Vehículo a reparar
     * @param cliente Cliente dueño del vehículo
     */
    public OrdenServicio(int numeroOrden, Vehiculo vehiculo, Cliente cliente){
        this.numeroOrden = numeroOrden;
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.fechaIngreso = LocalDate.now();
        this.estado = EstadoMantenimiento.PENDIENTE;
        this.costoEstimado = vehiculo.calcularCostoMantenimiento();
    }
    
    // ==================== MÉTODOS ====================
    
    /**
     * Inicia el mantenimiento del vehículo.
     */
    public void iniciarMantenimiento(){
        if(estado == EstadoMantenimiento.PENDIENTE){
            estado = EstadoMantenimiento.EN_PROCESO;
            System.out.println("Mantenimiento iniciado para la orden #" + numeroOrden);
        }
    }
    
    /**
     * Completa el mantenimiento del vehículo.
     * 
     * @param costoReal Costo real del mantenimiento
     */
    public void completarMantenimiento(double costoReal){
        if(estado == EstadoMantenimiento.EN_PROCESO){
            this.costoReal = costoReal;
            this.fechaSalida = LocalDate.now();
            this.estado = EstadoMantenimiento.COMPLETADO;
            System.out.println("Mantenimiento completado para la orden #" + numeroOrden);
        }
    }
    
    /**
     * Cancela la orden de servicio.
     */
    public void cancelarOrden(){
        this.estado = EstadoMantenimiento.CANCELADO;
        System.out.println("Orden #" + numeroOrden + "cancelada");
    }
    
    /**
     * Calcula el monto total a pagar por el mantenimiento.
     * 
     * @return Monto total (el mayor entre costo real y estimado)
     */
    public double calcularMontoTotal(){
        return Math.max(costoEstimado, costoReal);
    }
    
    // ==================== GETTERS Y SETTERS ====================

    public int getNumeroOrden() {
        return numeroOrden;
    }

    public void setNumeroOrden(int numeroOrden) {
        this.numeroOrden = numeroOrden;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public EstadoMantenimiento getEstado() {
        return estado;
    }

    public void setEstado(EstadoMantenimiento estado) {
        this.estado = estado;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public double getCostoEstimado() {
        return costoEstimado;
    }

    public void setCostoEstimado(double costoEstimado) {
        this.costoEstimado = costoEstimado;
    }

    public double getCostoReal() {
        return costoReal;
    }

    public void setCostoReal(double costoReal) {
        this.costoReal = costoReal;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
}
// fin de la clase OrdenServicio