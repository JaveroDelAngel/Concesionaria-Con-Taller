package model;

import enums.TipoVehiculo;
import enums.TipoCombustible;

/**
 * Clase que representa un camión de carga.
 * Hereda de Vehículo y sobrescribe los métodos abstractos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class Camion extends Vehiculo{
    
    // ==================== ATRIBUTOS ESPECÍFICOS ====================
    
    /** Capacidad de carga en toneladas */
    private double capacidadCargaToneladas;
    
    /** Número de ejes */
    private int numeroEjes;
    
    /** Indica si tiene sistema de refrigeración */
    private boolean tieneRefrigeracion;
    
    /** Altura máxima en metros */
    private double alturaMaxima;
    
    /** Tipo de carrocería */
    private String tipoCarroceria;
    
    //==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase Camion.
     * 
     * @param marca Marca del autobús
     * @param modelo Modelo del autobús
     * @param anio Año de fabricación
     * @param kilometraje Kilometraje recorrido
     * @param placa Placa de identificación
     * @param combustible Tipo de combustible
     * @param capacidadCargaToneladas Capacidad de carga en toneladas
     * @param numeroEjes Número de ejes
     * @param tieneRefrigeracion Indica si tiene refrigeración
     * @param alturaMaxima Altura máxima en metros
     * @param tipoCarroceria Tipo de carrocería
     */
    public Camion(String marca, String modelo, int anio, double kilometraje, 
            String placa, TipoCombustible combustible, double capacidadCargaToneladas,
            int numeroEjes, boolean tieneRefrigeracion, double alturaMaxima,
            String tipoCarroceria){
        super(marca, modelo, anio, kilometraje, placa, TipoVehiculo.CAMION, combustible);
        this.capacidadCargaToneladas = capacidadCargaToneladas;
        this.numeroEjes = numeroEjes;
        this.tieneRefrigeracion = tieneRefrigeracion;
        this.alturaMaxima = alturaMaxima;
        this.tipoCarroceria = tipoCarroceria;
    }
    
    //==================== MÉTODOS SOBRESCRITOS ====================
    
    /**
     * Calcula el costo de mantenimiento del camión.
     * Costo base: $150,000 + $10,000 por eje + $20,000 por toneladas de carga.
     * 
     * @return Costo del mantenimiento
     */
    @Override
    public double calcularCostoMantenimiento(){
        double costoBase = 150000;
        return costoBase + (numeroEjes * 1000) + (capacidadCargaToneladas * 20000);
    }
    
    /**
     * Obtiene la capacidad del camión en toneladas de carga.
     * 
     * @return Capacidad de carga
     */
    @Override
    public int obtenerCapacidad(){
        return (int) capacidadCargaToneladas;
    }
    
    //==================== GETTERS Y SETTERS ====================

    public double getCapacidadCargaToneladas() {
        return capacidadCargaToneladas;
    }

    public void setCapacidadCargaToneladas(double capacidadCargaToneladas) {
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    public int getNumeroEjes() {
        return numeroEjes;
    }

    public void setNumeroEjes(int numeroEjes) {
        this.numeroEjes = numeroEjes;
    }

    public boolean isTieneRefrigeracion() {
        return tieneRefrigeracion;
    }

    public void setTieneRefrigeracion(boolean tieneRefrigeracion) {
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    public double getAlturaMaxima() {
        return alturaMaxima;
    }

    public void setAlturaMaxima(double alturaMaxima) {
        this.alturaMaxima = alturaMaxima;
    }

    public String getTipoCarroceria() {
        return tipoCarroceria;
    }

    public void setTipoCarroceria(String tipoCarroceria) {
        this.tipoCarroceria = tipoCarroceria;
    }
    
}
// fin de la clase Camion