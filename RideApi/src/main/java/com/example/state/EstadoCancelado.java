package com.example.state;

import com.example.model.Viaje;

public class EstadoCancelado implements EstadoViaje {
    @Override
    public void asignar(Viaje viaje) {
        throw new IllegalStateException("Viaje cancelado");
    }

    @Override
    public void iniciar(Viaje viaje) {
        throw new IllegalStateException("Viaje cancelado");
    }

    @Override
    public void finalizar(Viaje viaje) {
        throw new IllegalStateException("Viaje cancelado");
    }

    @Override
    public void cancelar(Viaje viaje) {
        throw new IllegalStateException("Viaje ya cancelado");
    }

    @Override
    public String getNombre() {
        return "Cancelado";
    }
}

