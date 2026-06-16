package model;

import enums.TipoVehiculo;
import enums.TipoCombustible;

/**
 * Clase abstracta que representa un vehículo genérico.
 * Contiene los atributos y métodos comunes a todos los vehículos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public abstract class Vehiculo {
    // ==================== ATRIBUTOS ====================
    
    /** Marca del vehículo */
    private String marca;
    
    /** Modelo del vehículo */
    private String modelo;
    
    /** Año de fabricación */
    private int anio;
    
    /** Kilometraje recorrido */
    private double kilometraje;
    
    /** Placa de identificación */
    private String placa;
    
    /** Tipo de vehículo */
    private TipoVehiculo tipo;
    
    /** Tipo de combustible que utiliza */
    private TipoCombustible combustible;
    
    /** Disponibilidad del vehículo (para venta o taller) */
    private boolean disponible;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase Vehiculo.
     * 
     * @param marca Marca del vehículo
     * @param modelo Modelo del vehículo
     * @param anio Año de fabricación
     * @param kilometraje Kilomatraje recorrido
     * @param placa Placa de identificación
     * @param tipo Tipo de vehículo
     * @param combustible Tipo de combustible
     */
    public Vehiculo(String marca, String modelo, int anio, double kilometraje, String placa, TipoVehiculo tipo, TipoCombustible combustible){
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.kilometraje = kilometraje;
        this.placa = placa;
        this.tipo = tipo;
        this.combustible = combustible;
        this.disponible = true;
    }
    
    // ==================== MÉTODOS ABSTRACTOS ====================
    
    /**
     * Calcula el costo de mantenimiento del vehículo.
     * Este método debe ser implementado por cada clase hija.
     * 
     * @return Costo total del mantenimiento
     */
    public abstract double calcularCostoMantenimiento();
    
    /**
     * Obtiene la capacidad del vehículo (número de pasajeros o carga).
     * Este método debe ser implementado por cada clase hija.
     * 
     * @return Capacidad del vehículo
     */
    public abstract int obtenerCapacidad();
    
    // ==================== MÉTODOS CONCRETOS ====================
    
    /**
     * Registra kilómetros adicionales recorridos.
     * 
     * @param km Kilómetros a agregar
     */
    public void registrarKilometraje(double km){
        this.kilometraje += km;
    }
    
    /**
     * Verifica si el vehículo necesita mantenimiento.
     * Un vehículo necesita mantenimiento si supera los 5000 km.
     * 
     * @return true si necesita mantenimiento
     */
    public boolean necesitaMantenimiento(){
        return kilometraje > 5000;
    }
    
    /**
     * Obtiene información básica del vehículo.
     * 
     * @return String con la información del vehículo
     */
    public String getInfo(){
        return String.format("%s %s (%d) - Placa: %s - KM: %.0f",
                marca, modelo, anio, placa, kilometraje);
    }
    
    // ==================== GETTERS Y SETTERS ====================

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }

    public TipoCombustible getCombustible() {
        return combustible;
    }

    public void setCombustible(TipoCombustible combustible) {
        this.combustible = combustible;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    
}
