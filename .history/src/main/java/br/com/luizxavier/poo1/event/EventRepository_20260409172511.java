package br.com.luizxavier.poo1.event;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventModel, UUID> {
    List<EventModel> findByIdUser(String idUser);
}
