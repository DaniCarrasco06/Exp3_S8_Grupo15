package com.minimarket.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE = "exchange.guias.despacho";

    public static final String QUEUE_GUIAS = "cola.guias.despacho";
    public static final String ROUTING_KEY_GUIAS = "guias.despacho";

    public static final String QUEUE_GUIAS_ERROR = "cola.guias.despacho.error";
    public static final String ROUTING_KEY_GUIAS_ERROR = "guias.despacho.error";

    @Bean
    public DirectExchange guiasExchange() {
        return new DirectExchange(EXCHANGE, true, false);
    }

    @Bean
    public Queue colaGuias() {
        return QueueBuilder.durable(QUEUE_GUIAS).build();
    }

    @Bean
    public Queue colaGuiasError() {
        return QueueBuilder.durable(QUEUE_GUIAS_ERROR).build();
    }

    @Bean
    public Binding bindingGuias(Queue colaGuias, DirectExchange guiasExchange) {
        return BindingBuilder.bind(colaGuias).to(guiasExchange).with(ROUTING_KEY_GUIAS);
    }

    @Bean
    public Binding bindingGuiasError(Queue colaGuiasError, DirectExchange guiasExchange) {
        return BindingBuilder.bind(colaGuiasError).to(guiasExchange).with(ROUTING_KEY_GUIAS_ERROR);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter jsonMessageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter);
        return template;
    }
}
