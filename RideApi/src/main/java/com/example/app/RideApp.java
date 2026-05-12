package com.example.app;

import com.example.builder.ViajeBuilder;
import com.example.factory.ViajeFactory;
import com.example.mediator.CentralViajesMediator;
import com.example.model.Viaje;
import com.example.observer.Conductor;
import com.example.observer.Pasajero;
import com.example.observer.UIObserver;

public class RideApp {
    private static RideApp instancia;

    private final ViajeFactory factory;
    private CentralViajesMediator mediator;

    private RideApp() {
        this.factory = new ViajeFactory();
    }

    public static synchronized RideApp getInstance() {
        if (instancia == null) {
            instancia = new RideApp();
        }
        return instancia;
    }

    public void configurarMediator(CentralViajesMediator mediator) {
        if (mediator == null) {
            throw new IllegalArgumentException("Mediator requerido");
        }
        this.mediator = mediator;
    }

    public Viaje solicitarViaje(Pasajero pasajero, String tipoViaje) {
        if (mediator == null) {
            throw new IllegalStateException("Mediator no configurado en RideApp");
        }
        System.out.println("[RideApp] Solicitud recibida");
        Viaje viaje = factory.crearViaje(tipoViaje);
        ViajeBuilder builder = new ViajeBuilder(viaje)
                .setWifi(true)
                .setMascota(false)
                .setEquipaje(true)
                .setAireAcondicionado(true)
                .setMusica(true)
                .setNumeroPasajeros(1);

        viaje = builder.build();
        viaje.setPasajero(pasajero);
        viaje.agregarObservador(pasajero);
        viaje.agregarObservador(new UIObserver());

        Conductor conductor = mediator.asignarConductor(viaje);
        viaje.setConductor(conductor);
        viaje.agregarObservador(conductor);

        viaje.asignarConductor(conductor);
        return viaje;
    }
}
