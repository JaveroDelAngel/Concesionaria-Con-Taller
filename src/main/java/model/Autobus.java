package model;

import enums.TipoVehiculo;
import enums.TipoCombustible;

/**
 * Clase que representa un autobús de pasajeros.
 * Hereda de Vehiculo y sobrescribe los métodos abstractos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class Autobus extends Vehiculo{
    
    // ==================== ATRIBUTOS ESPECÍFICOS ====================
    
    /** Número de asientos */
    private int numeroAsientos;
    
    /** Indica si tiene Wi-Fi a bordo */
    private boolean tieneWifi;
    
    /** Indica si tiene baño */
    private boolean tieneBano;
    
    /** Indica si tiene sistema de entretenimiento */
    private boolean tieneEntretenimiento;
    
    /** Número de puertas */
    private int numeroPuertas;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase Autobus.
     * 
     * @param marca Marca del autobús
     * @param modelo Modelo del autobús
     * @param anio Año de fabricación
     * @param kilometraje Kilometraje recorrido
     * @param placa Placa de identificación
     * @param combustible Tipo de combustible
     * @param numeroAsientos Número de asientos
     * @param tieneWifi Indica si tiene Wi-Fi
     * @param tieneBano Indica si tiene baño
     * @param tieneEntretenimiento Indica si tiene entretenimiento
     * @param numeroPuertas Número de puertas
     */
    public Autobus(String marca, String modelo, int anio, double kilometraje, 
            String placa, TipoCombustible combustible, int numeroAsientos,
            boolean tieneWifi, boolean tieneBano, boolean tieneEntretenimiento, 
            int numeroPuertas){
        super(marca, modelo, anio, kilometraje, placa, TipoVehiculo.AUTOBUS, combustible);
        this.numeroAsientos = numeroAsientos;
        this.tieneWifi = tieneWifi;
        this.tieneBano = tieneBano;
        this.tieneEntretenimiento = tieneEntretenimiento;
        this.numeroPuertas = numeroPuertas;
    }
    
    // ==================== MÉTODOS SOBRESCRITOS ====================
    
    /**
     * Calcula el costo de mantenimiento del autobús.
     * Costo base: $200,000 + $5,000 por asiento.
     * 
     * @return Costo del mantenimiento
     */
    @Override
    public double calcularCostoMantenimiento(){
        double costoBase = 200000;
        return costoBase + (numeroAsientos * 5000);
    }
    
    /**
     * Obtiene la capacidad del autobús en pasajeros.
     * 
     * @return Número de asientos disponibles
     */
    @Override
    public int obtenerCapacidad(){
        return numeroAsientos;
    }
    
    // ==================== GETTERS Y SETTERS ==========

    public int getNumeroAsientos() {
        return numeroAsientos;
    }

    public void setNumeroAsientos(int numeroAsientos) {
        this.numeroAsientos = numeroAsientos;
    }

    public boolean isTieneWifi() {
        return tieneWifi;
    }

    public void setTieneWifi(boolean tieneWifi) {
        this.tieneWifi = tieneWifi;
    }

    public boolean isTieneBano() {
        return tieneBano;
    }

    public void setTieneBano(boolean tieneBano) {
        this.tieneBano = tieneBano;
    }

    public boolean isTieneEntretenimiento() {
        return tieneEntretenimiento;
    }

    public void setTieneEntretenimiento(boolean tieneEntretenimiento) {
        this.tieneEntretenimiento = tieneEntretenimiento;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }
    
}
//fin de la clase Autobús