package model;

import enums.TipoVehiculo;
import enums.TipoCombustible;

/**
 * Clase que representa un automóvil particular.
 * Hereda de Vehiculo y sobrescribe los métodos abstractos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class Auto extends Vehiculo {
    
    // ==================== ATRIBUTOS ESPECÍFICOS ====================
    
    /** Número de puertas*/
    private int numeroPuertas;
    
    /** Indica si tiene aire acondicionado */
    private boolean tieneAireAcondicionado;
    
    /** Tipo de transmisión (Manual/Automática)*/
    private String transmision;
    
    /** Cilindraje del motor en litros */
    private double cilindraje;
    
    /** Indica si tiene sistema ABS */
    private boolean tieneABS;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Consturctor de la clase Auto.
     * 
     * @param marca Marca del auto.
     * @param modelo Modelo del auto
     * @param anio Año de fabricación
     * @param kilometraje Kilometraje recorrido
     * @param placa Placa de identificación
     * @param combustible Tipo de combustible
     * @param numeroPuertas Número de puertas
     * @param tieneAireAcondicionado Indica si tiene aire acondicionado
     * @param transmision Tipo de transmisión
     * @param cilindraje Cilindraje en litros
     * @param tieneABS
     */
    public Auto(String marca, String modelo, int anio, double kilometraje,
            String placa, TipoCombustible combustible, int numeroPuertas,
            boolean tieneAireAcondicionado, String transmision,
            double cilindraje, boolean tieneABS) {
        super(marca, modelo, anio, kilometraje, placa, TipoVehiculo.AUTO, combustible);
        this.numeroPuertas = numeroPuertas;
        this.tieneAireAcondicionado = tieneAireAcondicionado;
        this.transmision = transmision;
        this.cilindraje = cilindraje;
        this.tieneABS = tieneABS;
    }
    
    // ==================== MÉTODOS SOBRESCRITOS ====================
    
    /**
     * Calcula el costo de mantenimiento del auto.
     * Costo base: $50,000 + $5,000 por año de antigüedad.
     * 
     * @return Costo del mantenimiento
     */
    @Override
    public double calcularCostoMantenimiento(){
        int antiguedad = 2024 - getAnio();
        double costoBase = 50000;
        return costoBase + (antiguedad * 5000);
    }
    
    /**
     * Obtiene la capacidad dle auto en pasajeros.
     * Los autos generalmente tienen capacidad para 5 personas.
     * 
     * @return Número de pasajeros
     */
    @Override
    public int obtenerCapacidad(){
        return 5;
    }
    
    // ==================== GETTERS Y SETTERS ====================

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public boolean isTieneAireAcondicionado() {
        return tieneAireAcondicionado;
    }

    public void setTieneAireAcondicionado(boolean tieneAireAcondicionado) {
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }

    public String getTransmision() {
        return transmision;
    }

    public void setTransmision(String transmision) {
        this.transmision = transmision;
    }

    public double getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(double cilindraje) {
        this.cilindraje = cilindraje;
    }

    public boolean isTieneABS() {
        return tieneABS;
    }

    public void setTieneABS(boolean tieneABS) {
        this.tieneABS = tieneABS;
    }
    
}
// Fin de la clase Auto