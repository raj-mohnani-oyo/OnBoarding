package com.example.spring_security.basic;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableMethodSecurity(jsr250Enabled=true,securedEnabled=true)
public class BasicAuthSecurityConfiguration {
	
    @Bean
SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/h2-console/**").authenticated() // allow anyone to access H2 console
			.requestMatchers("/users").hasRole("USER")
			.requestMatchers("/admin/**").hasRole("ADMIN")
            .anyRequest().authenticated()
        )
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )
        .httpBasic(Customizer.withDefaults())
        .csrf(csrf -> csrf.disable())   // disable CSRF for APIs
        .headers(headers -> headers
            .frameOptions(frame -> frame.disable()) // allow frames for H2 console
        );

    return http.build();
}


    @Bean
public UserDetailsService userDetailsService(DataSource dataSource) {
    UserDetails user = User.withUsername("raj")   
            .password("dummy")
            .passwordEncoder(str -> passwordEncoder().encode(str))
            .roles("USER")                       
            .build();

    UserDetails admin = User.withUsername("admin")
            .password("dummy")
            .passwordEncoder(str -> passwordEncoder().encode(str))
            .roles("ADMIN")
            .build();

    var jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

    if (!jdbcUserDetailsManager.userExists("raj")) {
        jdbcUserDetailsManager.createUser(user);
    }
    if (!jdbcUserDetailsManager.userExists("admin")) {
        jdbcUserDetailsManager.createUser(admin);
    }

    return jdbcUserDetailsManager;  // ✅ not InMemory
}


	@Bean 
	public BCryptPasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
    @Bean
    public DataSource datasource() {
        return new EmbeddedDatabaseBuilder()
                .setType(EmbeddedDatabaseType.H2)
                .addScript("schema.sql")
                .build();
    }
}
