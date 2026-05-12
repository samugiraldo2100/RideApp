package com.example.observer;

import com.example.model.Viaje;

public class UIObserver implements Observador {
    @Override
    public void actualizar(String evento, Viaje viaje) {
        System.out.println("[Observer] UI notificada: " + evento);
    }
}

