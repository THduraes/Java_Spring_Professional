package com.cursodevsuperior.aulas;

import com.cursodevsuperior.aulas.entities.Order;
import com.cursodevsuperior.aulas.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class AulasApplication implements CommandLineRunner {

	private OrderService orderService;
	public AulasApplication(OrderService orderService) {
		this.orderService = orderService;
	}
	public static void main(String[] args) {
		SpringApplication.run(AulasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Integer code = sc.nextInt();
		Double basic = sc.nextDouble();
		Double discount = sc.nextDouble();
		Order order = new Order(code, basic, discount);
		System.out.printf("Pedido código %d%n", code);
		System.out.printf("Valor total: R$: %.2f", orderService.total(order));
		sc.close();
	}
}
