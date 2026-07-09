package com.minimarket.mensajeria;

import com.minimarket.config.RabbitMQConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class GuiaDespachoProducer {

    private static final Logger log = LoggerFactory.getLogger(GuiaDespachoProducer.class);

    private final RabbitTemplate rabbitTemplate;

    public GuiaDespachoProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarGuia(GuiaDespachoMensaje mensaje) {
        try {
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.ROUTING_KEY_GUIAS,
                    mensaje);
            log.info("Guia {} enviada a la cola {}", mensaje.getNumeroGuia(), RabbitMQConfig.QUEUE_GUIAS);
        } catch (AmqpException ex) {
            log.error("Fallo el envio de la guia {} a la cola 1: {}", mensaje.getNumeroGuia(), ex.getMessage());
            enviarAColaError(mensaje, ex.getMessage());
        }
    }

    private void enviarAColaError(GuiaDespachoMensaje mensaje, String motivo) {
        try {
            GuiaDespachoErrorMensaje errorMensaje = new GuiaDespachoErrorMensaje(mensaje, motivo);
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.ROUTING_KEY_GUIAS_ERROR,
                    errorMensaje);
            log.warn("Guia {} almacenada en la cola de errores {}", mensaje.getNumeroGuia(), RabbitMQConfig.QUEUE_GUIAS_ERROR);
        } catch (AmqpException ex) {

            log.error("No fue posible publicar en la cola de errores para la guia {}: {}",
                    mensaje.getNumeroGuia(), ex.getMessage());
        }
    }
}
