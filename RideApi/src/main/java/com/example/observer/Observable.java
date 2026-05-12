package com.example.observer;

public interface Observable {
    void agregarObservador(Observador observador);
    void removerObservador(Observador observador);
    void notificarObservadores(String evento);
}

