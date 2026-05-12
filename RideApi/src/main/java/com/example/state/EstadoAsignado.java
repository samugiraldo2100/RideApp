package com.example.state;

import com.example.model.Viaje;

public class EstadoAsignado implements EstadoViaje {
    @Override
    public void asignar(Viaje viaje) {
        throw new IllegalStateException("Viaje ya asignado");
    }

    @Override
    public void iniciar(Viaje viaje) {
        viaje.notificarObservadores("Viaje iniciado");
        viaje.cambiarEstado(new EstadoEnCamino());
    }

    @Override
    public void finalizar(Viaje viaje) {
        throw new IllegalStateException("No se puede finalizar: viaje no iniciado");
    }

    @Override
    public void cancelar(Viaje viaje) {
        viaje.notificarObservadores("Viaje cancelado");
        viaje.cambiarEstado(new EstadoCancelado());
    }

    @Override
    public String getNombre() {
        return "Asignado";
    }
}

