package foro.hub.api.topicos;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Table(name ="topicos")
@Entity(name="Topico")

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String titulo;
    private String mensaje;
    //private String fechaDeCreacion;
    private LocalDate fechaDeCreacion;

    @Enumerated(EnumType.STRING)
    private statusTopico statustopico;
    private String autor;
    private String curso;


    public Topico(DatosRegistroTopico datos) {
        this.id= null;
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaDeCreacion = datos.fechaDeCreacion();
        this.statustopico = datos.statustopico();
        this.autor = datos.autor();
        this.curso = datos.curso();
    }

    public void actualizarInformaciones(@Valid DatosActualizacionTopico datos) {

        if (datos.mensaje()!= null) {
            this.mensaje = datos.mensaje();
        }

        if (datos.autor()!= null) {
            this.autor = datos.autor();
        }

        if (datos.curso()!= null) {
            this.curso = datos.curso();
        }

    }
}