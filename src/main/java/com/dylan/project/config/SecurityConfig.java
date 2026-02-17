package com.dylan.project.config;

import javax.management.relation.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.DefaultWebSecurityExpressionHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.dylan.project.service.MyUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private MyUserDetailsService myUserDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private JwtAccessDeniedHandler jwtAccessDeniedHandler;

    @Autowired
    private JwtAuthEntryPoint jwtAuthEntryPoint;

    @Bean
    public SecurityFilterChain security(HttpSecurity http) throws Exception{

        http.csrf(csrf->csrf.disable())
        // .cors(cors->{})//enable cors
        .formLogin(formlogin -> formlogin.disable())
        .httpBasic(httbasic -> httbasic.disable())
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .exceptionHandling(ex -> ex
            .authenticationEntryPoint(jwtAuthEntryPoint)
            .accessDeniedHandler(jwtAccessDeniedHandler)
        )
        .authorizeHttpRequests(request -> request
            .requestMatchers("/api/auth/**", "/error").permitAll()
            .requestMatchers("/api/users/test1").hasRole("MANAGER")
            .requestMatchers("/api/users/test2").hasRole("EMPLOYEE")
            .requestMatchers("/api/users/test3").hasRole("CUSTOMER")
            .requestMatchers("/api/users/**").hasRole("ADMIN")
            .anyRequest()
            .authenticated()
        )
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();

    }

    // RBAC Hierarchy 
    @Bean
    public RoleHierarchy roleHierarchy(){

        RoleHierarchyImpl hierarchy = new RoleHierarchyImpl();
        hierarchy.setHierarchy("""
                    ROLE_ADMIN > ROLE_MANAGER
                    ROLE_MANAGER > ROLE_EMPLOYEE
                    ROLE_EMPLOYEE > ROLE_CUSTOMER
                """);
        return hierarchy;

    }

    @Bean
    public DefaultWebSecurityExpressionHandler expressionHanlder (RoleHierarchy roleHierarchy){

        DefaultWebSecurityExpressionHandler handler = new DefaultWebSecurityExpressionHandler();
        
        return handler;

    }


    @Bean
    public AuthenticationProvider authProv(){

        DaoAuthenticationProvider dao = new DaoAuthenticationProvider();
        dao.setPasswordEncoder(new BCryptPasswordEncoder(12));
        dao.setUserDetailsService(myUserDetailsService);

        return dao;
    }

    @Bean
    public AuthenticationManager authManager (AuthenticationConfiguration authConfig) throws Exception{


        return authConfig.getAuthenticationManager();
    }

    public String test(){

        return "hey";
    }

    
}
