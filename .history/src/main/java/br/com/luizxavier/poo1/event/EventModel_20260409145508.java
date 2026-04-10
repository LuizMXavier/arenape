package br.com.luizxavier.poo1.event;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name="tb_events")
public class EventModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Alterado para o padrão moderno
    private UUID id;


    private String nome;

    private LocalDateTime data;

    private String categoria;
    
    @Column(length = 100) // Aumenta o limite de caracteres para a descrição
    private String descricao;

    private Integer ingressosTotal;

    private Integer ingressosVendidos;

    private String imagemUrl;

    private UUID organizadorId;

    @CreationTimestamp
    private LocalDateTime createdAt;
}