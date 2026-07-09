package com.minimarket.mensajeria;

import com.minimarket.config.RabbitMQConfig;
import com.minimarket.entity.GuiaDespachoProcesada;
import com.minimarket.repository.GuiaDespachoProcesadaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;


@Component
public class GuiaDespachoConsumer {

    private static final Logger log = LoggerFactory.getLogger(GuiaDespachoConsumer.class);

    private final GuiaDespachoProcesadaRepository procesadaRepository;

    public GuiaDespachoConsumer(GuiaDespachoProcesadaRepository procesadaRepository) {
        this.procesadaRepository = procesadaRepository;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_GUIAS)
    public void consumirGuia(GuiaDespachoMensaje mensaje) {
        GuiaDespachoProcesada procesada = new GuiaDespachoProcesada();
        procesada.setNumeroGuia(mensaje.getNumeroGuia());
        procesada.setTransportistaNombre(mensaje.getTransportistaNombre());
        procesada.setFechaDespacho(mensaje.getFechaDespacho());
        procesada.setDestino(mensaje.getDestino());
        procesada.setFechaProcesado(LocalDateTime.now());

        procesadaRepository.save(procesada);
        log.info("Guia {} consumida de la cola 1 y guardada en Oracle Cloud", mensaje.getNumeroGuia());
    }
}
