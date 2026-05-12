package com.example;

import com.example.app.RideApp;
import com.example.mediator.CentralViajes;
import com.example.mediator.CentralViajesMediator;
import com.example.model.Viaje;
import com.example.observer.Conductor;
import com.example.observer.Pasajero;

public class Main {
    public static void main(String[] args) {
        Conductor conductor = new Conductor("Carlos");
        CentralViajesMediator mediator = new CentralViajes(conductor);

        Pasajero pasajero = new Pasajero("Sara");
        pasajero.setMediator(mediator);

        RideApp app = RideApp.getInstance();
        app.configurarMediator(mediator);

        pasajero.solicitarViaje();
        Viaje viaje = app.solicitarViaje(pasajero, "premium");

        viaje.iniciarViaje();
        viaje.finalizarViaje();
    }
}