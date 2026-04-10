package br.com.luizxavier.poo1.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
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
    public ResponseEntity<Object> createEvent(@RequestBody EventModel eventModel, HttpServletRequest request) {
    // Se o JSON enviado estiver errado, o Spring nem entra aqui. 
    // Ele já retorna um erro 400 (Bad Request) automaticamente.
        var idUser = request.getAttribute("idUser").toString();
        eventModel.setIdUser(idUser);
        var eventSaved = this.eventRepository.save(eventModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventRepository.save(eventModel));
}


}
