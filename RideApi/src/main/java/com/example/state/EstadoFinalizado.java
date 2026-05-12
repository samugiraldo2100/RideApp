package com.example.state;

import com.example.model.Viaje;

public class EstadoFinalizado implements EstadoViaje {
    @Override
    public void asignar(Viaje viaje) {
        throw new IllegalStateException("Viaje finalizado");
    }

    @Override
    public void iniciar(Viaje viaje) {
        throw new IllegalStateException("Viaje finalizado");
    }

    @Override
    public void finalizar(Viaje viaje) {
        throw new IllegalStateException("Viaje ya finalizado");
    }

    @Override
    public void cancelar(Viaje viaje) {
        throw new IllegalStateException("Viaje finalizado");
    }

    @Override
    public String getNombre() {
        return "Finalizado";
    }
}

