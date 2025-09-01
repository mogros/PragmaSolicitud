package co.com.autenticacion.domain.repository;

import co.com.autenticacion.domain.model.Solicitud;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface SolicitudRepository extends ReactiveCrudRepository<Solicitud, Long> {
    Flux<Solicitud> findByNombreClienteContainingIgnoreCase(String nombre);
}
