package co.com.autenticacion.application.service;

import co.com.autenticacion.domain.model.Solicitud;
import co.com.autenticacion.domain.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.*;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository repository;

    @Transactional
    public Mono<Solicitud> crear(Solicitud solicitud) {
        solicitud.setEstado("Pendiente de revisión");
        return repository.save(solicitud);
    }

    @Transactional
    public Mono<Solicitud> actualizar(Long id, Solicitud solicitud) {
        return repository.findById(id)
                .flatMap(existing -> {
                    if (solicitud.getMonto() != null) existing.setMonto(solicitud.getMonto());
                    if (solicitud.getPlazoMeses() != null) existing.setPlazoMeses(solicitud.getPlazoMeses());
                    if (solicitud.getTipoPrestamo() != null) existing.setTipoPrestamo(solicitud.getTipoPrestamo());
                    return repository.save(existing);
                });
    }

    public Mono<Void> eliminar(Long id) {
        return repository.deleteById(id);
    }

    public Flux<Solicitud> listarTodo() {
        return repository.findAll();
    }

    public Mono<Solicitud> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Flux<Solicitud> buscarPorNombre(String nombre) {
        return repository.findByNombreClienteContainingIgnoreCase(nombre);
    }
}
