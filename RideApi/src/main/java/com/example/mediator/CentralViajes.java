package com.example.mediator;

import com.example.model.Viaje;
import com.example.observer.Conductor;
import com.example.observer.Pasajero;

public class CentralViajes implements CentralViajesMediator {
    private final Conductor conductorDisponible;

    public CentralViajes(Conductor conductorDisponible) {
        this.conductorDisponible = conductorDisponible;
    }

    @Override
    public void solicitarViaje(Pasajero pasajero) {
        System.out.println("[Mediator] Solicitud enviada por pasajero: " + pasajero.getNombre());
    }

    @Override
    public Conductor asignarConductor(Viaje viaje) {
        System.out.println("[Mediator] Conductor asignado");
        return conductorDisponible;
    }
}

