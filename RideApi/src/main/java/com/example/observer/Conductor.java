package com.example.observer;

import com.example.model.Viaje;

public class Conductor implements Observador {
    private final String nombre;

    public Conductor(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void actualizar(String evento, Viaje viaje) {
        System.out.println("[Observer] Conductor notificado: " + evento);
    }
}

