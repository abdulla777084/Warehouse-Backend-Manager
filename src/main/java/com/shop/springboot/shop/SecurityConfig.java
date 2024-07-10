package com.shop.springboot.shop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Конфигурация безопасности для приложения.
 */
@Configuration
public class SecurityConfig {

    /**
     * Настраивает цепочку фильтров безопасности.
     * Этот метод определяет правила безопасности для HTTP-запросов:
     * - Все запросы должны использовать HTTPS.
     * - Все запросы должны быть аутентифицированы.
     * - Использование базовой HTTP-аутентификации.
     * - Отключение CSRF-защиты.
     *
     * @param http Объект HttpSecurity для настройки безопасности HTTP-запросов.
     * @return Объект SecurityFilterChain с настроенной цепочкой фильтров безопасности.
     * @throws Exception В случае ошибки конфигурации безопасности.
     */
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .requiresChannel(channel ->
                        channel.anyRequest().requiresSecure())
                .authorizeRequests(authorize ->
                        //authorize.anyRequest().permitAll())
                        authorize.anyRequest().authenticated()) //authorize only authenticated sessions
                .httpBasic(Customizer.withDefaults()) //will use default authentication
                .csrf().disable()
                .build();
    }
}
