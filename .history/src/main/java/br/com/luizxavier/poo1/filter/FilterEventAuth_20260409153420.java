package br.com.luizxavier.poo1.filter;

import java.io.IOException;
import java.net.http.HttpResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;


@Component
public class FilterEventAuth extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpResponse response, FilterChain filterChain) 
    throws ServletException, IOException {
        
        }
        
    }