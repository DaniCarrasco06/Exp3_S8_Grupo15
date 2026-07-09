package com.minimarket.controller;

import com.minimarket.dto.GuiaDespachoRequestDTO;
import com.minimarket.dto.GuiaDespachoResponseDTO;
import com.minimarket.entity.GuiaDespacho;
import com.minimarket.service.GuiaDespachoService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/guias")
public class GuiaDespachoController {

    private final GuiaDespachoService guiaDespachoService;

    public GuiaDespachoController(GuiaDespachoService guiaDespachoService) {
        this.guiaDespachoService = guiaDespachoService;
    }

    // 1) Crear guias de despacho
    @PostMapping
    @PreAuthorize("hasAnyRole('GESTION_GUIAS','ADMINISTRADOR')")
    public ResponseEntity<GuiaDespachoResponseDTO> crearGuia(@Valid @RequestBody GuiaDespachoRequestDTO dto) {
        GuiaDespacho creada = guiaDespachoService.crear(mapearDesdeDTO(new GuiaDespacho(), dto));
        return ResponseEntity.ok(GuiaDespachoResponseDTO.fromEntity(creada));
    }

    // 2) Subir guias generadas a S3
    @PostMapping(value = "/{id}/subir-s3", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('GESTION_GUIAS','ADMINISTRADOR')")
    public ResponseEntity<GuiaDespachoResponseDTO> subirGuiaS3(@PathVariable Long id,
                                                                @RequestParam("archivo") MultipartFile archivo) throws IOException {
        GuiaDespacho actualizada = guiaDespachoService.subirGuiaAS3(
                id, archivo.getBytes(), archivo.getOriginalFilename(), archivo.getContentType());
        return ResponseEntity.ok(GuiaDespachoResponseDTO.fromEntity(actualizada));
    }

    // 3) Descargar guias con validacion de permisos (rol exclusivo)
    @GetMapping("/{id}/descargar")
    @PreAuthorize("hasAnyRole('DESCARGA_GUIAS','ADMINISTRADOR')")
    public ResponseEntity<byte[]> descargarGuia(@PathVariable Long id) {
        GuiaDespacho guia = guiaDespachoService.findById(id);
        if (guia == null) {
            return ResponseEntity.notFound().build();
        }
        byte[] contenido = guiaDespachoService.descargarGuia(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + guia.getNumeroGuia() + ".pdf\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(contenido);
    }

    // 4) Modificar o actualizar guias
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('GESTION_GUIAS','ADMINISTRADOR')")
    public ResponseEntity<GuiaDespachoResponseDTO> actualizarGuia(@PathVariable Long id,
                                                                    @Valid @RequestBody GuiaDespachoRequestDTO dto) {
        GuiaDespacho actualizada = guiaDespachoService.actualizar(id, mapearDesdeDTO(new GuiaDespacho(), dto));
        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(GuiaDespachoResponseDTO.fromEntity(actualizada));
    }

    // 5) Eliminar guias especificas
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('GESTION_GUIAS','ADMINISTRADOR')")
    public ResponseEntity<Void> eliminarGuia(@PathVariable Long id) {
        if (guiaDespachoService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        guiaDespachoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // 6) Consultar guias por transportista y fecha
    @GetMapping
    @PreAuthorize("hasAnyRole('GESTION_GUIAS','ADMINISTRADOR')")
    public List<GuiaDespachoResponseDTO> consultarGuias(
            @RequestParam(required = false) String transportista,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return guiaDespachoService.consultarPorTransportistaYFecha(transportista, fecha).stream()
                .map(GuiaDespachoResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    private GuiaDespacho mapearDesdeDTO(GuiaDespacho guia, GuiaDespachoRequestDTO dto) {
        guia.setNumeroGuia(dto.getNumeroGuia());
        guia.setTransportistaNombre(dto.getTransportistaNombre());
        guia.setTransportistaId(dto.getTransportistaId());
        guia.setFechaDespacho(dto.getFechaDespacho());
        guia.setDestino(dto.getDestino());
        return guia;
    }
}
