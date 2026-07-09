package com.minimarket.mensajeria;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;


public class GuiaDespachoMensaje implements Serializable {

    private Long guiaId;
    private String numeroGuia;
    private String transportistaNombre;
    private LocalDate fechaDespacho;
    private String destino;
    private LocalDateTime timestampEnvio;

    public GuiaDespachoMensaje() {
    }

    public GuiaDespachoMensaje(Long guiaId, String numeroGuia, String transportistaNombre,
                                LocalDate fechaDespacho, String destino) {
        this.guiaId = guiaId;
        this.numeroGuia = numeroGuia;
        this.transportistaNombre = transportistaNombre;
        this.fechaDespacho = fechaDespacho;
        this.destino = destino;
        this.timestampEnvio = LocalDateTime.now();
    }

    public Long getGuiaId() {
        return guiaId;
    }

    public void setGuiaId(Long guiaId) {
        this.guiaId = guiaId;
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public void setNumeroGuia(String numeroGuia) {
        this.numeroGuia = numeroGuia;
    }

    public String getTransportistaNombre() {
        return transportistaNombre;
    }

    public void setTransportistaNombre(String transportistaNombre) {
        this.transportistaNombre = transportistaNombre;
    }

    public LocalDate getFechaDespacho() {
        return fechaDespacho;
    }

    public void setFechaDespacho(LocalDate fechaDespacho) {
        this.fechaDespacho = fechaDespacho;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDateTime getTimestampEnvio() {
        return timestampEnvio;
    }

    public void setTimestampEnvio(LocalDateTime timestampEnvio) {
        this.timestampEnvio = timestampEnvio;
    }
}
