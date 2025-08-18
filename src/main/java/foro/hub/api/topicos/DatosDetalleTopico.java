package foro.hub.api.topicos;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDate fechaDeCreacion,
        statusTopico statustopico,
        String autor,
        String curso

) {

    public DatosDetalleTopico(Topico topico){
        this(topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getStatustopico(),
                topico.getAutor(),
                topico.getCurso());
    }
}
