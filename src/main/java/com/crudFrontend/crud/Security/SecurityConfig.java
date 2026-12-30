package com.crudFrontend.crud.Security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  final SecurityFilter securityfilter;

  SecurityConfig(SecurityFilter securityfilter) {
    this.securityfilter = securityfilter;
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
   return http
        .csrf(csrf -> csrf.disable())
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(authorize -> authorize
          
           //Públicos
           .requestMatchers("/auth/**").permitAll()
           .requestMatchers("/imagens/**").permitAll()
           .requestMatchers(HttpMethod.GET, "/jogos/**").permitAll() 
           
           //Apenas Administradores
           .requestMatchers(HttpMethod.POST,"/jogos/**").hasRole("ADMIN")
           .requestMatchers(HttpMethod.PUT,"/jogos/**").hasRole("ADMIN")
           .requestMatchers(HttpMethod.DELETE,"/jogos/**").hasRole("ADMIN")

           .requestMatchers(HttpMethod.PATCH, "/pessoa/*/promover").hasRole("ADMIN")
            
           // Usuários autenticados (USER ou ADMIN)
           .requestMatchers("/carrinho/**").permitAll()
           .requestMatchers("/pagamentos/**").authenticated()
           .requestMatchers("/pessoa/**").permitAll()

           .requestMatchers("/error").permitAll()

           .anyRequest().authenticated()

        ).addFilterBefore(securityfilter, UsernamePasswordAuthenticationFilter.class)
        .build();

  }

  @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
      throws Exception {
    return authenticationConfiguration.getAuthenticationManager();
  }

}
