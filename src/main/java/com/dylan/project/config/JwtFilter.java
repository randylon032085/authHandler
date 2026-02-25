package com.dylan.project.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.dylan.project.exception.InvalidTokenException;
import com.dylan.project.service.JwtService;
import com.dylan.project.service.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;


    @Autowired
    private ApplicationContext appContext;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
                
                 String path = request.getServletPath();

                 if(path.startsWith("/auth/") || path.startsWith("/error")){

                            filterChain.doFilter(request, response);

                            return;

                 }
// ========================================================================================================
                String authHeader = request.getHeader("Authorization");

                System.out.println("JwtFilter AuthHeader " + authHeader);

                String token = null;
                String username = null;

                if(authHeader != null && authHeader.startsWith("Bearer ")){

                    token = authHeader.substring(7);
                    username = jwtService.extractUsername(token);
                    System.out.println("Extracted Username : " + username);
                }

           
                

                if(username != null && SecurityContextHolder.getContext().getAuthentication() == null){

                    UserDetails ud = appContext.getBean(MyUserDetailsService.class).loadUserByUsername(username);

                    if(jwtService.validateToken(token, ud)){
                        UsernamePasswordAuthenticationToken userPAT = new UsernamePasswordAuthenticationToken(null, null, ud.getAuthorities());

                        userPAT.setDetails(new WebAuthenticationDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(userPAT);

                    }
                }filterChain.doFilter(request, response);
      
    }
    
}
