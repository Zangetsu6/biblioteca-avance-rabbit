package com.biblioteca.microservices.config;


import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

	@Value("${app.queue.log}")
	private String queueLog;

	@Bean
	public Queue logQueue() {
		return new Queue(queueLog, true, false, false);
	}

	@Bean
	public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
		RabbitAdmin admin = new RabbitAdmin(connectionFactory);
		admin.declareQueue(logQueue());
		return admin;
	}

	/*
	 * 
	 * @RabbitListener(queues = "${app.queue.log}") public void
	 * 
	 * recibirMensaje(String mensaje) {
	 * 
	 * System.out.println("\n************************************************");
	 * 
	 * System.out.println("MENSAJE RECIBIDO DESDE LA COLA: " + mensaje);
	 * 
	 * System.out.println("************************************************\n"); }
	 * 
	 */

	@Bean
	public CommandLineRunner enviarMensajeDePrueba(RabbitTemplate rabbitTemplate) {
		return args -> {
			String mensaje = "Hola Mundo";
			rabbitTemplate.convertAndSend(queueLog, mensaje);
			System.out.println(">>> MENSAJE DE PRUEBA ENVIADO A: " + queueLog);

		};

	}
}