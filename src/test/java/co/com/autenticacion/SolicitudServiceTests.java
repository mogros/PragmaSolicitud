package co.com.autenticacion;

import co.com.autenticacion.application.service.SolicitudService;
import co.com.autenticacion.domain.model.Solicitud;
import co.com.autenticacion.domain.repository.SolicitudRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;
import reactor.core.publisher.*;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class SolicitudServiceTests {

    @Mock
    SolicitudRepository repository;

    @InjectMocks
    SolicitudService service;

    Solicitud solicitud;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        solicitud = Solicitud.builder()
                .id(1L)
                .documentoIdentidad("12345678")
                .nombreCliente("Juan Perez")
                .monto(5000.0)
                .plazoMeses(12)
                .tipoPrestamo("Personal")
                .build();
    }

    @Test
    void testCrearSolicitud() {
        when(repository.save(any())).thenReturn(Mono.just(solicitud));

        StepVerifier.create(service.crear(solicitud))
                .expectNextMatches(s -> s.getNombreCliente().equals("Juan Perez") && "Pendiente de revisión".equals(s.getEstado()))
                .verifyComplete();

        verify(repository, times(1)).save(any());
    }

    @Test
    void testListarTodo() {
        when(repository.findAll()).thenReturn(Flux.just(solicitud));

        StepVerifier.create(service.listarTodo().collectList())
                .expectNextMatches(list -> list.size() == 1 && list.get(0).getNombreCliente().equals("Juan Perez"))
                .verifyComplete();
    }

    @Test
    void testEliminar() {
        when(repository.deleteById(1L)).thenReturn(Mono.empty());

        StepVerifier.create(service.eliminar(1L))
                .verifyComplete();

        verify(repository, times(1)).deleteById(1L);
    }
}
