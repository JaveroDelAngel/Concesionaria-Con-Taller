package service;

import model.Vehiculo;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un cliente de la consesionaria.
 * Gestiona los vehículos comprados por el cliente.
 * 
 * @author Eitan Jatniel Tiburcio Del Angel
 * @version 1.0.0
 */
public class Cliente {
    
    // ==================== ATRIBUTOS ====================
    
    /** Nombre del cliente */
    private String nombre;
    
    /** RUT del cliente */
    private String rut;
    
    /** Teléfono de contacto */
    private String telefono;
    
    /** Correo electrónico */
    private String email;
    
    /** Dirección del cliente */
    private String direccion;
    
    /** Lista de vehículos comprados por el cliente */
    private List<Vehiculo> vehiculosComprados;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor de la clase Cliente.
     * 
     * @param nombre Nombre del cliente
     * @param rut RUT del cliente
     * @param telefono Teléfono de contacto
     * @param email Correo electrónico
     * @param direccion Dirección del cliente
     */
    public Cliente(String nombre, String rut, String telefono, String email, String direccion){
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.vehiculosComprados = new ArrayList<>();
    }
    
    // ==================== MÉTODOS ====================
    
    /**
     * Registra la compra de un vehículo por parte del cliente.
     * 
     * @param v Vehículo comprado
     */
    public void comprarVehiculo(Vehiculo v){
        vehiculosComprados.add(v);
        v.setDisponible(false);
        System.out.println("Cliente " + nombre + " compró: " + v.getInfo());
    }
    
    /**
     * Registra la compra de un vehículo por parte del cliente.
     * 
     * @param v Vehículo a vender
     */
    public void venderVehiculo(Vehiculo v){
        if(vehiculosComprados.add(v)){
            v.setDisponible(true);
            System.out.println("Cliente " + nombre + " vendió: " + v.getInfo());
        }
    }
    
    /**
     * Obtiene la cantidad de vehículos que posee el cliente.
     * 
     * @return Número de vehículos
     */
    public int getCantidadVehiculos(){
        return vehiculosComprados.size();
    }
    
    // ==================== GETTERS Y SETTERS ====================

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Vehiculo> getVehiculosComprados() {
        return vehiculosComprados;
    }
}
// fin de la clase Cliente