package com.minimarket.repository;

import com.minimarket.entity.GuiaDespacho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface GuiaDespachoRepository extends JpaRepository<GuiaDespacho, Long> {

    Optional<GuiaDespacho> findByNumeroGuia(String numeroGuia);

    List<GuiaDespacho> findByTransportistaNombreContainingIgnoreCaseAndFechaDespacho(
            String transportistaNombre, LocalDate fechaDespacho);

    List<GuiaDespacho> findByTransportistaNombreContainingIgnoreCase(String transportistaNombre);

    List<GuiaDespacho> findByFechaDespacho(LocalDate fechaDespacho);
}
