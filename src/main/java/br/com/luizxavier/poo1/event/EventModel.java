package br.com.luizxavier.poo1.event;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

@Data
@Entity(name="tb_events")
public class EventModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "O nome não pode estar em branco")
    private String nome;

    @NotNull(message = "A data é obrigatória")
    @FutureOrPresent(message = "A data deve ser hoje ou no futuro")
    private LocalDateTime data;

    @NotBlank(message = "A categoria é obrigatória")
    private String categoria;

    @NotBlank(message = "A descrição é obrigatória")
    private String descricao;

    @NotNull(message = "O total de ingressos é obrigatório")
    @Min(value = 1, message = "O evento deve ter no mínimo 1 ingresso")
    private Integer ingressosTotal;

    @Min(value = 0)
    private Integer ingressosVendidos;

    @URL(message = "A URL da imagem deve ser um endereço web válido (ex: http://...).")
    private String imagemUrl;

    private UUID idUser;


    @CreationTimestamp
    private LocalDateTime createdAt;
}