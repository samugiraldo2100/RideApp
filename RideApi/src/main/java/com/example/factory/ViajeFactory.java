package com.example.factory;

import com.example.model.Viaje;
import com.example.model.ViajeCompartido;
import com.example.model.ViajeEconomico;
import com.example.model.ViajeMoto;
import com.example.model.ViajePremium;

public class ViajeFactory {
    public Viaje crearViaje(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de viaje requerido");
        }
        return switch (tipo.toLowerCase()) {
            case "economico" -> {
                System.out.println("[Factory] Creando viaje economico");
                yield new ViajeEconomico();
            }
            case "premium" -> {
                System.out.println("[Factory] Creando viaje premium");
                yield new ViajePremium();
            }
            case "moto" -> {
                System.out.println("[Factory] Creando viaje moto");
                yield new ViajeMoto();
            }
            case "compartido" -> {
                System.out.println("[Factory] Creando viaje compartido");
                yield new ViajeCompartido();
            }
            default -> throw new IllegalArgumentException("Tipo de viaje desconocido: " + tipo);
        };
    }
}

