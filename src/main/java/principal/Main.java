package principal;

import model.*;
import service.*;
import util.*;
import enums.*;
import java.util.ArrayList;
import java.util.List;

/**
* Clase principal del Sistema de Concesionaria con Taller.
* Demuestra el uso de herencia y polimorfismo con diferentes tipos de vehículos. 
* 
* @author Eitan Jatniel Tiburcio Del Angel
* @version 1.0.0
*/
public class Main {
    
    /**
    *Método principal que ejecuta la demostración del sistema.
    *@param args Argumentos de línea de comandos (no utilizados)
    */
    public static void main(String[] args) {
        System.out.println("=". repeat(60));
        System.out.println( "CONCESIONARIA CON TALLER - DEMOSTRACIÓN");
        System.out.println("=". repeat (60));

        // ==================== POLIMORFISMO EN ACCION ====================
        // Crear una lista de tipo Vehiculo (clase base)
        List<Vehiculo> vehiculos = new ArrayList<>();

        System.out.println("\n1. CREANDO VEHICULOS DE DIFERENTES TIPOS...");

        // Crear vehículos usando polimorfismo
        Vehiculo auto = new Auto( "Toyota", "Corolla", 2020, 15000, "ABC123",
        TipoCombustible. GASOLINA, 4, true, "Manual", 1.8, true);

        Vehiculo moto = new Moto( "Yamaha", "MT-07", 2021, 8000, "XYZ789",
        TipoCombustible.GASOLINA, 689, false, "Disco", 220, true);

        Vehiculo camion = new Camion( "Volvo", "FH16", 2019, 120000, "DEF456",
        TipoCombustible.DIESEL, 25.0, 3, false, 4.2, "Lona");

        Vehiculo camioneta = new Camioneta( "Ford", "Ranger", 2022, 5000, "GH1789",
        TipoCombustible.DIESEL, true, 800, 2, true, true);

        Vehiculo autobus = new Autobus( "Mercedes", "Sprinter", 2020, 80000, "JKL012",
        TipoCombustible.DIESEL, 25, true, true, true, 2);

        vehiculos. add (auto); 
        vehiculos. add(moto); 
        vehiculos. add( camion); 
        vehiculos. add( camioneta); 
        vehiculos. add( autobus);

        // ==================== DEMOSTRACIÓN DE POLIMORFIRMO ====================

        System.out.println("\n2. DEMOSTRACIÓN DE POLIMORFISMO: ");
        System.out.println("    (Recorriendo lista de Vehiculos y llamando a métodos polimorfos)");
        System.out.println("-".repeat(60));

        for(Vehiculo v : vehiculos ){
        System.out.printf("Vehículo: %-20s | Costo Mantenimiento: $%,.0f | Capacidad: %d\n",
                v.getMarca() + " " + v.getModelo(),
                v.calcularCostoMantenimiento(),
                v.obtenerCapacidad());

        // ==================== CLIENTES ====================
        System.out.println("\n3. CREANDO CLIENTES…");
        Cliente cliente1 = new Cliente ("Juan Peréz", "12.345.678-9", "+56912345678", "juan@mail.com", "Av. Principal 123");
        Cliente cliente2 = new Cliente ("María López", "98.765.432-1", "+56987654321", "maria@mail.com", "Calle Secundaria 456");

        // ==================== COMPRAS ====================
        System.out.println("\n4. REGISTRANDO COMPRAS... ");
        cliente1.comprarVehiculo(auto);
        cliente1.comprarVehiculo(moto);
        cliente2.comprarVehiculo(camioneta);

        // ==================== TALLER ====================
        System.out.println("\n5. CREANDO TALLER...");
        Taller taller = new Taller("Taller Central", "Av. Taller 789", "+56212345678", 5);

        // ==================== ÒRDENES DE SERVICIO ====================
        System.out.println("\n6. CREANDO ÒRDENES DE SERVICIO... ");
        OrdenServicio orden1 = new OrdenServicio(1001, auto, cliente1);
        OrdenServicio orden2 = new OrdenServicio(1002, camioneta, cliente2);

        taller.recibirVehiculo(orden1);
        taller.recibirVehiculo(orden2);

        // ==================== PROCESAR MANTENIMIENTO ====================
        System.out.println("\n7. PROCESANDO MANTENIMIENTO... ");
        orden1.iniciarMantenimiento();
        orden1.completarMantenimiento(58000);

        orden2.iniciarMantenimiento();
        orden2.completarMantenimiento(95000);

        // ==================== ENTREGAR VEHÌCULOS ====================
        System.out.println("\n8. ENTREGANDO VEHÌCULOS... ");
        taller.entregarVehiculo(1001);
        taller.entregarVehiculo(1002);

        // ==================== FACTURACIÒN ====================
        System.out.println("\n9. GENERANDO FACTURAS... ");
        GeneradorFactura.generarFactura(orden1);
        GeneradorFactura.generarFactura(orden2);

        // ==================== ESTADÌSTICAS ====================
        System.out.println("\n10. ESTADÌSTICAS DEL TALLER: ");
        System.out.printf("Ingresos totales: $%,.0f\n", taller.calcularIngresosTotales() );
        System.out.printf("Òrdenes completadas: %d\n", taller.getOrdenesPorEstado(EstadoMantenimiento.COMPLETADO).size() );

        System.out.println("\n" + "-".repeat(60));
        System.out.println("DEMOSTRACIÒN DE POLIMORFISMO COMPLETADA");
        System.out.println("=".repeat(60));
    }

    }
}
