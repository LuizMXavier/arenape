package br.com.luizxavier.poo1.event;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import br.com.luizxavier.poo1.Utils;
import br.com.luizxavier.poo1.utils.Utils;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    @PostMapping("/")
    public ResponseEntity createEvent(@RequestBody EventModel eventModel, HttpServletRequest request) {
        Object idUserAttr = request.getAttribute("idUser");

        if (idUserAttr == null) {
            // Trate o erro ou lance uma exceção de não autorizado
            throw new RuntimeException("Usuário não autenticado no request");
        }

        var currentDate = LocalDateTime.now();
        if (currentDate.isAfter(eventModel.getData())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("A data do evento deve ser futura");

        }

        eventModel.setIdUser(idUserAttr.toString());
        var eventCreated = this.eventRepository.save(eventModel);
        return ResponseEntity.status(HttpStatus.OK).body(eventCreated);
    }

    @GetMapping("/")
    public List<EventModel> event(HttpServletRequest request) {
        Object idUserAttr = request.getAttribute("idUser");

        // Se for null, significa que o filtro não rodou ou falhou
        if (idUserAttr == null) {
            return List.of(); // Retorna uma lista vazia em vez de quebrar o servidor
        }

        var events = this.eventRepository.findByIdUser(idUserAttr.toString());
        return events;
    }
    @PutMapping("/{id}")
        public ResponseEntity update(@RequestBody EventModel eventModel, HttpServletRequest request, @PathVariable UUID id) {
            var event = this.eventRepository.findById(id).orElse(null);

            if (event == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Evento não encontrado");
            }

            Object idUserAttr = request.getAttribute("idUser");
            if (idUserAttr == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuário não autenticado");
            }

            if (!event.getIdUser().equals(idUserAttr.toString())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Sem permissão");
            }

            Utils.copyNonNullProperties(eventModel, event);
            var eventUpdated = this.eventRepository.save(event);
            return ResponseEntity.ok().body(eventUpdated);
        } // FECHA O MÉTODO
    } // FECHA A CLASSE

}
