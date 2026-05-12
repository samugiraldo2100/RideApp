package com.example.mediator;

import com.example.model.Viaje;
import com.example.observer.Conductor;
import com.example.observer.Pasajero;

public interface CentralViajesMediator {
    void solicitarViaje(Pasajero pasajero);
    Conductor asignarConductor(Viaje viaje);
}

