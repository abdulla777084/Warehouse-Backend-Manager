package com.shop.springboot.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

/**
 * Основной класс приложения Shop.
 */
@SpringBootApplication
public class ShopApplication {

	/**
	 * Конфигурация для управления пользователями в памяти.
	 *
	 * @return Реализация UserDetailsService для управления пользователями в памяти.
	 */
	@Bean
	UserDetailsService userDetailsService(){
		return new InMemoryUserDetailsManager(
				User.withDefaultPasswordEncoder()
						.username("aleksey")
						.password("aleksey")
						.roles("aleksey")
						.build()
		);
	}


	/**
	 * Точка входа в программу.
	 *
	 * @param args Аргументы командной строки.
	 */
	public static void main(String[] args) {
		SpringApplication.run(ShopApplication.class, args);
	}

}
