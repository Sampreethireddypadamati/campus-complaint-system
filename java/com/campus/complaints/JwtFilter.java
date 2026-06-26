package com.campus.complaints;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;



public class JwtFilter extends OncePerRequestFilter {

    private JwtUtility jwtUtility = new JwtUtility();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                   HttpServletResponse response,
                                   FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println("JWT FILTER HIT 🔥");

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            if (jwtUtility.validateToken(token)) {

                String email = jwtUtility.extractEmail(token);
                String role = jwtUtility.extractRole(token);

                request.setAttribute("email", email);
                request.setAttribute("role", role);
            }
        }

        filterChain.doFilter(request, response);
    }
}