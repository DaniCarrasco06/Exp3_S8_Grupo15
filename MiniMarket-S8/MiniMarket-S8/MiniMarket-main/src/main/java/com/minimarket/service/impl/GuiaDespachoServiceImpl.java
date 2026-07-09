package com.minimarket.service.impl;

import com.minimarket.entity.GuiaDespacho;
import com.minimarket.mensajeria.GuiaDespachoMensaje;
import com.minimarket.mensajeria.GuiaDespachoProducer;
import com.minimarket.repository.GuiaDespachoRepository;
import com.minimarket.service.GuiaDespachoService;
import com.minimarket.service.S3Service;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class GuiaDespachoServiceImpl implements GuiaDespachoService {

    private final GuiaDespachoRepository guiaDespachoRepository;
    private final GuiaDespachoProducer guiaDespachoProducer;
    private final S3Service s3Service;

    public GuiaDespachoServiceImpl(GuiaDespachoRepository guiaDespachoRepository,
                                    GuiaDespachoProducer guiaDespachoProducer,
                                    S3Service s3Service) {
        this.guiaDespachoRepository = guiaDespachoRepository;
        this.guiaDespachoProducer = guiaDespachoProducer;
        this.s3Service = s3Service;
    }

    @Override
    public GuiaDespacho crear(GuiaDespacho guia) {
        guia.setEstado(GuiaDespacho.EstadoGuia.PENDIENTE);
        GuiaDespacho guardada = guiaDespachoRepository.save(guia);

        GuiaDespachoMensaje mensaje = new GuiaDespachoMensaje(
                guardada.getId(),
                guardada.getNumeroGuia(),
                guardada.getTransportistaNombre(),
                guardada.getFechaDespacho(),
                guardada.getDestino());
        guiaDespachoProducer.enviarGuia(mensaje);

        guardada.setEstado(GuiaDespacho.EstadoGuia.ENVIADA_COLA);
        return guiaDespachoRepository.save(guardada);
    }

    @Override
    public GuiaDespacho findById(Long id) {
        return guiaDespachoRepository.findById(id).orElse(null);
    }

    @Override
    public GuiaDespacho actualizar(Long id, GuiaDespacho datos) {
        GuiaDespacho existente = findById(id);
        if (existente == null) {
            return null;
        }
        existente.setTransportistaNombre(datos.getTransportistaNombre());
        existente.setTransportistaId(datos.getTransportistaId());
        existente.setFechaDespacho(datos.getFechaDespacho());
        existente.setDestino(datos.getDestino());
        return guiaDespachoRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        guiaDespachoRepository.deleteById(id);
    }

    @Override
    public List<GuiaDespacho> consultarPorTransportistaYFecha(String transportista, LocalDate fecha) {
        if (transportista != null && fecha != null) {
            return guiaDespachoRepository.findByTransportistaNombreContainingIgnoreCaseAndFechaDespacho(transportista, fecha);
        } else if (transportista != null) {
            return guiaDespachoRepository.findByTransportistaNombreContainingIgnoreCase(transportista);
        } else if (fecha != null) {
            return guiaDespachoRepository.findByFechaDespacho(fecha);
        }
        return guiaDespachoRepository.findAll();
    }

    @Override
    public GuiaDespacho subirGuiaAS3(Long id, byte[] contenido, String nombreArchivo, String contentType) {
        GuiaDespacho guia = findById(id);
        if (guia == null) {
            throw new IllegalArgumentException("Guia no encontrada: " + id);
        }
        String key = "guias/" + guia.getNumeroGuia() + "/" + nombreArchivo;
        String url = s3Service.subirGuia(key, contenido, contentType);
        guia.setUrlS3(url);
        return guiaDespachoRepository.save(guia);
    }

    @Override
    public byte[] descargarGuia(Long id) {
        GuiaDespacho guia = findById(id);
        if (guia == null) {
            throw new IllegalArgumentException("Guia no encontrada: " + id);
        }
        if (guia.getUrlS3() == null) {
            throw new IllegalStateException("La guia " + guia.getNumeroGuia() + " aun no ha sido subida a S3");
        }
        String key = guia.getUrlS3().substring(guia.getUrlS3().indexOf(".com/") + 5);
        return s3Service.descargarGuia(key);
    }
}
