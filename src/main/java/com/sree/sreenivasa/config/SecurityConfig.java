
package com.sree.sreenivasa.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // Customers can submit enquiries without login
                .requestMatchers(HttpMethod.POST, "/api/enquiries").permitAll()

                // Admin authentication required
//                .requestMatchers("/api/**").authenticated()
                
                .anyRequest().permitAll()
            );
//            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
