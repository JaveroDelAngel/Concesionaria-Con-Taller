package model;

import enums.TipoVehiculo;
import enums.TipoCombustible;

/**
 * Clase que representa una motocicleta.
 * Hereda de Vehiculo y sobrescribe los métodos abstractos.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class Moto extends Vehiculo{
    
    // ==================== ATRIBUTOS ESPECÍFICOS ====================
    
    /** Cilindrada del motor en cc */
    private int cilindrada;
    
    /** Indica si tiene sidecar */
    private boolean tieneSidecar;
    
    /** Tipo de freno (Disco/Tambor) */
    private String tipoFreno;
    
    /** Velocidad máxima en km/h */
    private int velocidadMaxima;
    
    /** Indica si es deportiva */
    private boolean esDeportiva;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase Moto.
     * 
     * @param marca Marca del autobús
     * @param modelo Modelo del autobús
     * @param anio Año de fabricación
     * @param kilometraje Kilometraje recorrido
     * @param placa Placa de identificación
     * @param combustible Tipo de combustible
     * @param cilindrada Cilindrada en cc
     * @param tieneSidecar Indica si tiene sidecar
     * @param tipoFreno Tipo de freno
     * @param velocidadMaxima Velocidad máxima
     * @param esDeportiva Indica si es deportiva
     */
    public Moto(String marca, String modelo, int anio, double kilometraje, 
            String placa, TipoCombustible combustible, int cilindrada,
            boolean tieneSidecar, String tipoFreno, int velocidadMaxima,
            boolean esDeportiva){
        super(marca, modelo, anio, kilometraje, placa, TipoVehiculo.MOTO, combustible);
        this.cilindrada = cilindrada;
        this.tieneSidecar = tieneSidecar;
        this.tipoFreno = tipoFreno;
        this.velocidadMaxima = velocidadMaxima;
        this.esDeportiva = esDeportiva;
    }
    
    // ==================== MÉTODOS SOBRESCRITOS ====================
    
    /**
     * Calcula el costo de mantenimiento de la moto.
     * Costo base: $30,000 + $100 por cc de cilindrada.
     * 
     * @return Costo del mantenimiento
     */
    @Override
    public double calcularCostoMantenimiento(){
        double costoBase = 30000;
        return costoBase + (cilindrada * 100);
    }
    
    /**
     * Obtiene la capacidad de la moto.
     * Con sidecar: 2 pasajeros, sin sidecar: 1 pasajero + conductor.
     * 
     * @return Número de personas que pueden viajar.
     */
    @Override
    public int obtenerCapacidad(){
        return tieneSidecar ? 2 : 1;
    }
    
    // ==================== GETTERS Y SETTERS ====================

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public boolean isTieneSidecar() {
        return tieneSidecar;
    }

    public void setTieneSidecar(boolean tieneSidecar) {
        this.tieneSidecar = tieneSidecar;
    }

    public String getTipoFreno() {
        return tipoFreno;
    }

    public void setTipoFreno(String tipoFreno) {
        this.tipoFreno = tipoFreno;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    public boolean isEsDeportiva() {
        return esDeportiva;
    }

    public void setEsDeportiva(boolean esDeportiva) {
        this.esDeportiva = esDeportiva;
    }
    
}
// fin de la clase Moto