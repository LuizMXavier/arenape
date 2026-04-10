package br.com.luizxavier.poo1.event;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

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
        if(currentDate.isAfter(eventModel.getData())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("A data do evento deve ser futura");
            
        }

        eventModel.setIdUser(idUserAttr.toString());
        var eventCreated = this.eventRepository.save(eventModel);
        return ResponseEntity.status(HttpStatus.OK).body(eventCreated);
    }    

    @GetMapping("/")
    public List<EventModel> event(HttpServletRequest request) {
        Object idUserAttr = request.getAttribute("idUser");
        var events = this.eventRepository.findByIdUser(idUserAttr.toString());
        return events;
    }

    @PutMapping("path/{id}")
    public String putMethodName(@PathVariable String id, @RequestBody String entity) {
        //TODO: process PUT request
        
        return entity;
    }
    public EventModel updateEvent(@RequestBody EventModel eventModel, HttpServletRequest request, @PathVariable UUID id) {
        
        eventModel.setId(id);
        return this.eventRepository.save(eventModel);
    }

}
