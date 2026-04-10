package br.com.luizxavier.poo1.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.micrometer.observation.Observation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventRepository eventRepository;
    
    @PostMapping("/events")
    public ResponseEntity<Object> createEvent(@RequestBody EventModel eventModel) {
    // Se o JSON enviado estiver errado, o Spring nem entra aqui. 
    // Ele já retorna um erro 400 (Bad Request) automaticamente.
        return ResponseEntity.status(HttpStatus.CREATED).body(eventRepository.save(eventModel));
}


}
