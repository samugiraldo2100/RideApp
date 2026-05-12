package com.example.builder;

import com.example.model.Viaje;

public class ViajeBuilder {
    private final Viaje viaje;

    public ViajeBuilder(Viaje viaje) {
        this.viaje = viaje;
    }

    public ViajeBuilder setWifi(boolean wifi) {
        viaje.setWifi(wifi);
        return this;
    }

    public ViajeBuilder setMascota(boolean mascota) {
        viaje.setMascota(mascota);
        return this;
    }

    public ViajeBuilder setAireAcondicionado(boolean aireAcondicionado) {
        viaje.setAireAcondicionado(aireAcondicionado);
        return this;
    }

    public ViajeBuilder setEquipaje(boolean equipaje) {
        viaje.setEquipaje(equipaje);
        return this;
    }

    public ViajeBuilder setMusica(boolean musica) {
        viaje.setMusica(musica);
        return this;
    }

    public ViajeBuilder setNumeroPasajeros(int numeroPasajeros) {
        viaje.setNumeroPasajeros(numeroPasajeros);
        return this;
    }

    public Viaje build() {
        System.out.println("[Builder] Configurando viaje");
        return viaje;
    }
}

