package com.example.state;

import com.example.model.Viaje;

public class EstadoEnCamino implements EstadoViaje {
    @Override
    public void asignar(Viaje viaje) {
        throw new IllegalStateException("Viaje ya en camino");
    }

    @Override
    public void iniciar(Viaje viaje) {
        throw new IllegalStateException("Viaje ya iniciado");
    }

    @Override
    public void finalizar(Viaje viaje) {
        viaje.notificarObservadores("Viaje finalizado");
        viaje.cambiarEstado(new EstadoFinalizado());
    }

    @Override
    public void cancelar(Viaje viaje) {
        throw new IllegalStateException("No se puede cancelar: viaje en camino");
    }

    @Override
    public String getNombre() {
        return "EnCamino";
    }
}

