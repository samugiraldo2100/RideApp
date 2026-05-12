package com.example.observer;

import com.example.mediator.CentralViajesMediator;
import com.example.model.Viaje;

public class Pasajero implements Observador {
    private final String nombre;
    private CentralViajesMediator mediator;

    public Pasajero(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setMediator(CentralViajesMediator mediator) {
        this.mediator = mediator;
    }

    public void solicitarViaje() {
        if (mediator == null) {
            throw new IllegalStateException("Mediator no configurado");
        }
        mediator.solicitarViaje(this);
    }

    @Override
    public void actualizar(String evento, Viaje viaje) {
        System.out.println("[Observer] Pasajero notificado: " + evento);
    }
}

