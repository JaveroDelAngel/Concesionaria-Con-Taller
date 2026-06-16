package service;

import enums.EstadoMantenimiento;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el taller de mantenimiento.
 * Gestiona las órdenes de servicio de los vehículos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */

public class Taller {
    
    // ==================== ATRIBUTOS ====================
    
    /** Nombre del taller */
    private String nombre;
    
    /** Dirección del taller*/
    private String direccion;
    
    /** Télefono de contacto */
    private String telefono;
    
    /** Capacidad máxima de vehículos simultaneos */
    private int capacidadMaxima;
    
    /** Número de órdenes activas actualmente */
    private int ordenesActivas;
    
    /** Historial de todas las órdenes de servicio */
    private List<OrdenServicio> historialOrdenes;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase Taller.
     * 
     * @param nombre Nombre del taller
     * @param direccion Direccion del taller
     * @param telefono Télefono de contacto
     * @param capacidadMaxima Capacidad máxima de vehículos
     */
    public Taller(String nombre, String direccion, String telefono, int capacidadMaxima){
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.capacidadMaxima = capacidadMaxima;
        this.ordenesActivas = 0;
        this.historialOrdenes = new ArrayList<>();
    }
    
    // ==================== MÉTODOS ====================
    
    /**
     * Recibe un vehículo para mantenimiento.
     * 
     * @param orden Orden de servicio del vehículo
     */
    public void recibirVehiculo(OrdenServicio orden){
        if(ordenesActivas < capacidadMaxima){
            historialOrdenes.add(orden);
            ordenesActivas++;
            System.out.println("Vehículo recibido en taller. Orden #" + orden.getNumeroOrden());
        } else {
            System.out.println("Taller lleno. No se puede recibir más vehículos.");
        }
    }
    
    /**
     * Entrega un vehículo terminado al cliente.
     * 
     * 
     * @param numeroOrden Número de orden del vehículo a entregar
     */
    public void entregarVehiculo(int numeroOrden){
        for(OrdenServicio orden : historialOrdenes){
            if (orden.getNumeroOrden() == numeroOrden &&
                    orden.getEstado() == EstadoMantenimiento.COMPLETADO){
                ordenesActivas--;
                System.out.println("Vehículo entregado. Orden #" + numeroOrden);
                return;
            }
        }
        System.out.println("No se encontró orden completa #" + numeroOrden);
    }
    
    /**
     * Obtiene las órdenes de servicio filtradas por estado.
     * 
     * 
     * @param estado Estado deseado
     * @return Lista de órdenes con ese estado
     */
    public List<OrdenServicio> getOrdenesPorEstado(EstadoMantenimiento estado){
        List<OrdenServicio> resultado = new ArrayList<>();
        for (OrdenServicio orden : historialOrdenes){
            if (orden.getEstado() == estado){
                resultado.add(orden);
            }
        }
        return resultado;
    }
    
    /**
     * Calcula los ingresos totales del taller.
     * Suma todas las órdenes completadas.
     * 
     * @return Ingresos totales
     */
    public double calcularIngresosTotales(){
        double total = 0;
        for(OrdenServicio orden : historialOrdenes){
            if (orden.getEstado() == EstadoMantenimiento.COMPLETADO){
                total += orden.calcularMontoTotal();
            }
        }
        return total;
    }
    
    /**
     * Calcula los ingresos del talleren un periodo específico.
     * 
     * @param inicio Fecha inicio del período
     * @param fin Fecha fin del período
     * @return  Ingresos en el período
     */
    public double calcularIngresosPorPeriodo(LocalDate inicio, LocalDate fin){
        double total = 0;
        for(OrdenServicio orden : historialOrdenes){
            if (orden.getEstado() == EstadoMantenimiento.COMPLETADO &&
                    orden.getFechaSalida() != null &&
                    !orden.getFechaSalida().isBefore(inicio) &&
                    !orden.getFechaSalida().isAfter(fin)) {
                total += orden.calcularMontoTotal();
            }
        }
        return total;
    }
    
    // ==================== GETTERS Y SETTERS ====================

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getOrdenesActivas() {
        return ordenesActivas;
    }

    public void setOrdenesActivas(int ordenesActivas) {
        this.ordenesActivas = ordenesActivas;
    }

    public List<OrdenServicio> getHistorialOrdenes() {
        return historialOrdenes;
    }

}
// fin de la clase Taller