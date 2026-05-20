package com.student.management.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain)
        throws ServletException, IOException {

    String path = request.getServletPath();

    // ✅ PUBLIC APIs (no token required)
    if (path.startsWith("/auth") ||
            path.startsWith("/students") ||
        path.startsWith("/attendance")||
    path.startsWith("/fee") ||      // 🔥 ADD
    path.startsWith("/fees") ||     // 🔥 ADD
    path.startsWith("/payments") || // 🔥 ADD
    path.startsWith("/student_photos") ||
    path.equals("/students/check-email") ||
    path.equals("/students/check-roll")) {
    filterChain.doFilter(request, response);
    return;
}

    String authHeader = request.getHeader("Authorization");

    // ❌ Token missing → reject
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        return;
    }

    String token = authHeader.substring(7);

    try {
        String username = jwtUtil.extractUsername(token);
        String role = jwtUtil.extractRole(token);

        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        Collections.singleton(() -> "ROLE_" + role)
                );

        SecurityContextHolder.getContext().setAuthentication(auth);

    } catch (Exception e) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        return;
    }

    filterChain.doFilter(request, response);
}
}