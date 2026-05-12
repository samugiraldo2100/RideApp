package com.example.state;

import com.example.model.Viaje;

public interface EstadoViaje {
    void asignar(Viaje viaje);
    void iniciar(Viaje viaje);
    void finalizar(Viaje viaje);
    void cancelar(Viaje viaje);
    String getNombre();
}

