package co.com.autenticacion.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("solicitudes")
public class Solicitud {

    @Id
    private Long id;

    @NotBlank
    @Column("documento_identidad")
    private String documentoIdentidad;

    @NotBlank
    @Column("nombre_cliente")
    private String nombreCliente;

    @Positive
    @Column("monto")
    private Double monto;

    @Positive
    @Column("plazo_meses")
    private Integer plazoMeses;

    @NotBlank
    @Column("tipo_prestamo")
    private String tipoPrestamo;

    @Column("estado")
    private String estado;
}
