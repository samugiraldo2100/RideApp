package com.example.model;

import com.example.observer.Observable;
import com.example.observer.Observador;
import com.example.observer.Conductor;
import com.example.observer.Pasajero;
import com.example.state.EstadoSolicitado;
import com.example.state.EstadoViaje;

import java.util.ArrayList;
import java.util.List;

public abstract class Viaje implements Observable {
    private final String tipo;
    private boolean wifi;
    private boolean mascota;
    private boolean aireAcondicionado;
    private boolean equipaje;
    private boolean musica;
    private int numeroPasajeros;

    private EstadoViaje estado;
    private Pasajero pasajero;
    private Conductor conductor;
    private final List<Observador> observadores = new ArrayList<>();

    protected Viaje(String tipo) {
        this.tipo = tipo;
        this.estado = new EstadoSolicitado();
    }

    public String getTipo() {
        return tipo;
    }

    public EstadoViaje getEstado() {
        return estado;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public void setPasajero(Pasajero pasajero) {
        this.pasajero = pasajero;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    public void cambiarEstado(EstadoViaje nuevo) {
        this.estado = nuevo;
        System.out.println("[State] Estado actual: " + nuevo.getNombre());
    }

    public void asignarConductor(Conductor conductor) {
        this.conductor = conductor;
        estado.asignar(this);
    }

    public void iniciarViaje() {
        estado.iniciar(this);
    }

    public void cancelarViaje() {
        estado.cancelar(this);
    }

    public void finalizarViaje() {
        estado.finalizar(this);
    }

    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    public void setMascota(boolean mascota) {
        this.mascota = mascota;
    }

    public void setAireAcondicionado(boolean aireAcondicionado) {
        this.aireAcondicionado = aireAcondicionado;
    }

    public void setEquipaje(boolean equipaje) {
        this.equipaje = equipaje;
    }

    public void setMusica(boolean musica) {
        this.musica = musica;
    }

    public void setNumeroPasajeros(int numeroPasajeros) {
        this.numeroPasajeros = numeroPasajeros;
    }

    public boolean isWifi() {
        return wifi;
    }

    public boolean isMascota() {
        return mascota;
    }

    public boolean isAireAcondicionado() {
        return aireAcondicionado;
    }

    public boolean isEquipaje() {
        return equipaje;
    }

    public boolean isMusica() {
        return musica;
    }

    public int getNumeroPasajeros() {
        return numeroPasajeros;
    }

    @Override
    public void agregarObservador(Observador observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void removerObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(String evento) {
        for (Observador observador : observadores) {
            observador.actualizar(evento, this);
        }
    }
}

