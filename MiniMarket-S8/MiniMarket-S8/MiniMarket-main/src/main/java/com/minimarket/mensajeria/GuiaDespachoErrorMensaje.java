package com.minimarket.mensajeria;

import java.io.Serializable;
import java.time.LocalDateTime;


public class GuiaDespachoErrorMensaje implements Serializable {

    private GuiaDespachoMensaje mensajeOriginal;
    private String motivoError;
    private LocalDateTime timestampError;

    public GuiaDespachoErrorMensaje() {
    }

    public GuiaDespachoErrorMensaje(GuiaDespachoMensaje mensajeOriginal, String motivoError) {
        this.mensajeOriginal = mensajeOriginal;
        this.motivoError = motivoError;
        this.timestampError = LocalDateTime.now();
    }

    public GuiaDespachoMensaje getMensajeOriginal() {
        return mensajeOriginal;
    }

    public void setMensajeOriginal(GuiaDespachoMensaje mensajeOriginal) {
        this.mensajeOriginal = mensajeOriginal;
    }

    public String getMotivoError() {
        return motivoError;
    }

    public void setMotivoError(String motivoError) {
        this.motivoError = motivoError;
    }

    public LocalDateTime getTimestampError() {
        return timestampError;
    }

    public void setTimestampError(LocalDateTime timestampError) {
        this.timestampError = timestampError;
    }
}
