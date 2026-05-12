package com.example.observer;

import com.example.model.Viaje;

public interface Observador {
    void actualizar(String evento, Viaje viaje);
}

