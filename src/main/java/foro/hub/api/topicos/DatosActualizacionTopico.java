package foro.hub.api.topicos;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DatosActualizacionTopico(
        @NotNull Long id,
        String mensaje,
        String autor,
        String curso

) {
}
