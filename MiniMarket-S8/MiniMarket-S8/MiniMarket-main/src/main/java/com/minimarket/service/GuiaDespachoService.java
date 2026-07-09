package com.minimarket.service;

import com.minimarket.entity.GuiaDespacho;

import java.time.LocalDate;
import java.util.List;

public interface GuiaDespachoService {

    GuiaDespacho crear(GuiaDespacho guia);

    GuiaDespacho findById(Long id);

    GuiaDespacho actualizar(Long id, GuiaDespacho datos);

    void eliminar(Long id);

    List<GuiaDespacho> consultarPorTransportistaYFecha(String transportista, LocalDate fecha);

    GuiaDespacho subirGuiaAS3(Long id, byte[] contenido, String nombreArchivo, String contentType);

    byte[] descargarGuia(Long id);
}
