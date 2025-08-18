package foro.hub.api.topicos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record DatosRegistroTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @JsonFormat(pattern = "dd-MM-yyyy") LocalDate fechaDeCreacion,
        @NotNull statusTopico statustopico,
        @NotBlank String autor,
        @NotBlank String curso
) {}
