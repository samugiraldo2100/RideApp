package com.example.state;

import com.example.model.Viaje;

public class EstadoSolicitado implements EstadoViaje {
    @Override
    public void asignar(Viaje viaje) {
        viaje.notificarObservadores("Conductor asignado");
        viaje.cambiarEstado(new EstadoAsignado());
    }

    @Override
    public void iniciar(Viaje viaje) {
        throw new IllegalStateException("No se puede iniciar: viaje no asignado");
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
        return "Solicitado";
    }
}

