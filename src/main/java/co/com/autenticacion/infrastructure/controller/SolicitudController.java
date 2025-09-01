package co.com.autenticacion.infrastructure.controller;

import co.com.autenticacion.application.service.SolicitudService;
import co.com.autenticacion.domain.model.Solicitud;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/solicitud")
@RequiredArgsConstructor
public class SolicitudController {

    private final SolicitudService service;

    @PostMapping
    public Mono<Solicitud> crear(@Valid @RequestBody Solicitud solicitud) {
        return service.crear(solicitud);
    }

    @PutMapping("/{id}")
    public Mono<Solicitud> actualizar(@PathVariable Long id, @Valid @RequestBody Solicitud solicitud) {
        return service.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }

    @GetMapping
    public Flux<Solicitud> listarTodo() {
        return service.listarTodo();
    }

    @GetMapping("/{id}")
    public Mono<Solicitud> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public Flux<Solicitud> buscarPorNombre(@RequestParam String nombre) {
        return service.buscarPorNombre(nombre);
    }
}
