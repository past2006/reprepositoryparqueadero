package co.edu.usco.pw.webparqueadero.config;

import co.edu.usco.pw.webparqueadero.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Swagger permitido sin autenticación
                .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**",
                    "/swagger-resources/**",
                    "/webjars/**"
                ).permitAll()
                // Recursos estáticos
                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                // Login y error
                .requestMatchers("/login", "/error").permitAll()
                // API REST - requiere autenticación (manejado por roles en controller)
                .requestMatchers("/api/**").authenticated()
                // Vistas por rol
                .requestMatchers("/admin/**").hasRole("ADMINISTRADOR")
                .requestMatchers("/acomodador/**").hasAnyRole("ADMINISTRADOR", "ACOMODADOR")
                .requestMatchers("/cliente/**").hasAnyRole("ADMINISTRADOR", "ACOMODADOR", "CLIENTE")
                // Todo lo demás autenticado
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/dashboard", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            .exceptionHandling(ex -> ex
                .accessDeniedPage("/acceso-denegado")
            )
            // Deshabilitar CSRF para las APIs REST (para Swagger)
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/api/**", "/swagger-ui/**", "/v3/api-docs/**")
            );

        return http.build();
    }
}
