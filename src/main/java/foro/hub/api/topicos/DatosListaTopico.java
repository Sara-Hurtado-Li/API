package foro.hub.api.topicos;

import java.time.LocalDate;

public record DatosListaTopico(
        Long id,
        String título,
        String mensaje,
        //String FechaDeCreacion,
        LocalDate FechaDeCreacion,
        statusTopico statustopico,
        String autor,
        String curso
) {
    public DatosListaTopico(Topico topico) {
        this(topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getStatustopico(),
                topico.getAutor(),
                topico.getCurso());

    }
}
