package br.com.luizxavier.poo1.event;
package br.com.luizxavier.poo1.event;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*; 
import org.hibernate.validator.constraints.URL;
import lombok.Data;

@Data
@Entity(name="events")
public class EventModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Alterado para o padrão moderno
    private UUID id;

    @NotBlank(message = "O nome do evento é obrigatório e não pode estar em branco.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    private String nome;

    @NotNull(message = "A data do evento é obrigatória.")
    @FutureOrPresent(message = "A data do evento não pode estar no passado.")
    private LocalDate data;

    @NotBlank(message = "A categoria do evento é obrigatória.") // Mudado para NotBlank para strings
    private String categoria;

    @NotBlank(message = "A descrição do evento é obrigatória.")
    @Column(columnDefinition = "TEXT")
    private String descricao;

    @NotNull(message = "A quantidade total de ingressos é obrigatória.")
    @Min(value = 1, message = "O evento deve ter pelo menos 1 ingresso disponível.")
    private Integer ingressosTotal;

    @NotNull(message = "Informe 0 se nenhum ingresso foi vendido.")
    @Min(value = 0, message = "A quantidade de ingressos vendidos não pode ser negativa.")
    private Integer ingressosVendidos;

    @URL(message = "A URL da imagem deve ser um endereço web válido (ex: http://...).")
    private String imagemUrl;
}