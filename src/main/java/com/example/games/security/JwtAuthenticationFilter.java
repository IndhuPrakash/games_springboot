package com.example.games.security;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7); // remove "Bearer "
                String userId = jwtUtil.extractId(token);

                if (jwtUtil.isTokenValid(token, userId)) {
                    // Token valid — you can store user info in request attributes if needed
                    request.setAttribute("userId", userId);
                } else {
                    // Invalid token
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("Invalid or expired token");
                    return;
                }
            }
            // Continue with the next filter
            filterChain.doFilter(request, response);
        }
        catch (ExpiredJwtException e) {
            // Handle expired token cleanly
            writeError(response, HttpServletResponse.SC_UNAUTHORIZED, "Token expired. Please log in again.");

        } catch (Exception e) {
            // Handle any other parsing/validation errors
            writeError(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid or malformed token.");
        }
    }
    private void writeError(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\": \"" + message + "\"}");
    }
}
