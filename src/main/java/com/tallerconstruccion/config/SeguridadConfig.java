/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerconstruccion.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.tallerconstruccion.servicio.UsuarioServicio;

/**
 *
 * @author juanes
 */
@Configuration
public class SeguridadConfig {

    private final UsuarioServicio usuarioServicio;

    public SeguridadConfig(UsuarioServicio userService) {
        this.usuarioServicio = userService;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return nombreUsuario -> usuarioServicio.buscarPorUsuario(nombreUsuario)
            .map(u -> {
                System.out.println("🔍 Usuario encontrado: " + u.nombreUsuario +
                                   " | Rol: " + u.rol +
                                   " | Password: " + u.password);
                return User.withUsername(u.nombreUsuario)
                           .password(u.password)
                           .roles(u.rol.replace("ROLE_", "")) // limpia prefijo ROLE_
                           .build();
            })
            .orElseThrow(() ->
                new UsernameNotFoundException("Usuario no encontrado: " + nombreUsuario)
            );
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider auth = new DaoAuthenticationProvider();
        auth.setUserDetailsService(userDetailsService());
        auth.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); // solo para pruebas
        return auth;
    }

    @Bean
    public AuthenticationSuccessHandler successHandler() {
        return (request, response, authentication) -> {
            var authorities = authentication.getAuthorities();
            String rol = authorities.iterator().next().getAuthority();

            if (rol.equals("ROLE_ADMIN")) {
                response.sendRedirect("/dashboard");
            } else {
                response.sendRedirect("/");
            }
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authenticationProvider(authenticationProvider())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/css/**", "/js/**", "/img/**", "/fonts/**").permitAll() // ✅ permite los recursos estáticos
                .requestMatchers("/login", "/registro").permitAll()
                .requestMatchers("/dashboard/**").hasRole("ADMIN")
                .requestMatchers("/").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .successHandler(successHandler()) // ✅ manejador personalizado
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            .csrf(csrf -> csrf.disable()); // opcional: desactiva CSRF si estás probando

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }
}