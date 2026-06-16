package model;

import enums.TipoVehiculo;
import enums.TipoCombustible;

/**
 * Clase que representa una camioneta (SUV o pickup).
 * Hereda de la clase Vehiculo y sobrescribe los métodos abstractos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class Camioneta extends Vehiculo{
    
    // ==================== ATRIBUTOS ESPECÍFICOS ====================
    
    /** Indica si es 4x4 (tracción en las cuatro ruedas) */
    private boolean es4x4;
    
    /** Capacidad del maletero en litros */
    private int capacidadMaletero;
    
    /** Número de filas de asientos */
    private int numeroFilaAsientos;
    
    /** Indica si tiene techo solar */
    private boolean tieneTechoSolar;
    
    /** Indica si tiene cámara de reversa */
    private boolean tieneCamaraReversa;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase Camioneta.
     * 
     * @param marca Marca del autobús
     * @param modelo Modelo del autobús
     * @param anio Año de fabricación
     * @param kilometraje Kilometraje recorrido
     * @param placa Placa de identificación
     * @param combustible Tipo de combustible
     * @param es4x4 Indica si es 4x4
     * @param capacidadMaletero Capacidad del maletero en litros
     * @param numeroFilaAsientos Número de filas de asientos
     * @param tieneTechoSolar Indica si tiene techo solar
     * @param tieneCamaraReversa Indica si tiene cámara de reversa
     */
    public Camioneta(String marca, String modelo, int anio, double kilometraje, 
            String placa, TipoCombustible combustible, boolean es4x4,
            int capacidadMaletero, int numeroFilaAsientos,
            boolean tieneTechoSolar, boolean tieneCamaraReversa){
        super(marca, modelo, anio, kilometraje, placa, TipoVehiculo.CAMIONETA, combustible);
        this.es4x4 = es4x4;
        this.capacidadMaletero = capacidadMaletero;
        this.numeroFilaAsientos = numeroFilaAsientos;
        this.tieneTechoSolar = tieneTechoSolar;
        this.tieneCamaraReversa = tieneCamaraReversa;
    }
    
    // ==================== MÉTODOS SOBRESCRITOS ====================
    
    /**
     * Calcula el costo de mantenimiento de la camioneta.
     * Costo base: $80,000 + $10,000 si es 4x4.
     * 
     * @return Costo del mantenimiento
     */
    @Override
    public double calcularCostoMantenimiento(){
        double costoBase = 80000;
        if(es4x4) {
            costoBase += 10000;
        }
        return costoBase;
    }
    
    /**
     * Obtiene la capacidad de la camioneta en pasajeros.
     * Capacidad: número de filas * 3 pasajeros por fila.
     * 
     * @return Número de pasajeros
     */
    @Override
    public int obtenerCapacidad(){
        return numeroFilaAsientos * 3;
    }
    
    // ==================== GETTERS Y SETTERS ====================

    public boolean isEs4x4() {
        return es4x4;
    }

    public void setEs4x4(boolean es4x4) {
        this.es4x4 = es4x4;
    }

    public int getCapacidadMaletero() {
        return capacidadMaletero;
    }

    public void setCapacidadMaletero(int capacidadMaletero) {
        this.capacidadMaletero = capacidadMaletero;
    }

    public int getNumeroFilaAsientos() {
        return numeroFilaAsientos;
    }

    public void setNumeroFilaAsientos(int numeroFilaAsientos) {
        this.numeroFilaAsientos = numeroFilaAsientos;
    }

    public boolean isTieneTechoSolar() {
        return tieneTechoSolar;
    }

    public void setTieneTechoSolar(boolean tieneTechoSolar) {
        this.tieneTechoSolar = tieneTechoSolar;
    }

    public boolean isTieneCamaraReversa() {
        return tieneCamaraReversa;
    }

    public void setTieneCamaraReversa(boolean tieneCamaraReversa) {
        this.tieneCamaraReversa = tieneCamaraReversa;
    }
    
    
    
}
