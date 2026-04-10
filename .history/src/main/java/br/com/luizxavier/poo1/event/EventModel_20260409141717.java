package br.com.luizxavier.poo1.event;

import java.time.LocalDate;
import java.util.UUID;

import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.validator.constraints.URL;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.validation.constraints.*; // Importa NotNull, NotBlank, Size, Min, etc.
import org.hibernate.validator.constraints.URL; // Para a validação de URL
import jakarta.persistence.Id;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity(name="events")
public class EventModel {

    @Id
    @GeneratedValue(generator = "UUID")
    private UUID id;

    @NotBlank(message = "O nome do evento é obrigatório e não pode estar em branco.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    private String nome;

    @NotNull(message = "A data do evento é obrigatória.")
    @FutureOrPresent(message = "A data do evento não pode estar no passado.")
    private LocalDate data;

    @NotNull(message = "A categoria do evento é obrigatória.")

    private String categoria;

    @NotBlank(message = "A descrição do evento é obrigatória.")
    @Column(columnDefinition = "TEXT")
    private String descricao;

    @NotNull(message = "A quantidade total de ingressos é obrigatória.")
    @Min(value = 1, message = "O evento deve ter pelo menos 1 ingresso disponível.")
    private Integer ingressosTotal;

    @Min(value = 0, message = "A quantidade de ingressos vendidos não pode ser negativa.")
    private Integer ingressosVendidos;

    // Nova validação adicionada aqui!
    @URL(message = "A URL da imagem deve ser um endereço web válido (ex: http://...).")
    private String imagemUrl;
}
