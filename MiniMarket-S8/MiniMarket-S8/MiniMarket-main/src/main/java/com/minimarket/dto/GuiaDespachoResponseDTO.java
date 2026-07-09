package com.minimarket.dto;

import com.minimarket.entity.GuiaDespacho;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GuiaDespachoResponseDTO {

    private Long id;
    private String numeroGuia;
    private String transportistaNombre;
    private Long transportistaId;
    private LocalDate fechaDespacho;
    private String destino;
    private String estado;
    private String urlS3;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    public static GuiaDespachoResponseDTO fromEntity(GuiaDespacho guia) {
        GuiaDespachoResponseDTO dto = new GuiaDespachoResponseDTO();
        dto.id = guia.getId();
        dto.numeroGuia = guia.getNumeroGuia();
        dto.transportistaNombre = guia.getTransportistaNombre();
        dto.transportistaId = guia.getTransportistaId();
        dto.fechaDespacho = guia.getFechaDespacho();
        dto.destino = guia.getDestino();
        dto.estado = guia.getEstado() != null ? guia.getEstado().name() : null;
        dto.urlS3 = guia.getUrlS3();
        dto.fechaCreacion = guia.getFechaCreacion();
        dto.fechaActualizacion = guia.getFechaActualizacion();
        return dto;
    }

    public Long getId() {
        return id;
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public String getTransportistaNombre() {
        return transportistaNombre;
    }

    public Long getTransportistaId() {
        return transportistaId;
    }

    public LocalDate getFechaDespacho() {
        return fechaDespacho;
    }

    public String getDestino() {
        return destino;
    }

    public String getEstado() {
        return estado;
    }

    public String getUrlS3() {
        return urlS3;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }
}
