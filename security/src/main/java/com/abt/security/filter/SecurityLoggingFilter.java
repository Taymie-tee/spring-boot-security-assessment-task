package com.abt.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Slf4j
public class SecurityLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        filterChain.doFilter(request, response);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth != null && auth.isAuthenticated()) {
            log.info(
                    "User='{}' Method={} Endpoint={} Status={}",
                    auth.getName(),
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus()
            );
        } else {
            log.debug(
                    "Anonymous request Method={} Endpoint={} Status={}",
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus()
            );
        }
    }
}
