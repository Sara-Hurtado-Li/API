package foro.hub.api.controller;
import foro.hub.api.topicos.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/topicos")

public class TopicosController {

    @Autowired
    private TopicoRepository repository;

    @Transactional
    @PostMapping
//    public void registrar(@RequestBody @Valid DatosRegistroTopico datos) {
//        repository.save(new Topico(datos));
//    }

    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos, UriComponentsBuilder uriComponentsBuilder) {
        var topico = new Topico(datos);
        repository.save(topico);

        var uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));

    }


    //LISTANDO TOPICOS

    @GetMapping
/*
    public List<DatosListaTopico> listar(){
        return repository.findAll().stream().map(DatosListaTopico::new).toList();
    }

    //PAGINANDO  TOPICOS CON BUENAS PRÁCTICAS

    public Page<DatosListaTopico> listar(@PageableDefault(size=10, sort={"FechaDeCreacion"}) Pageable paginacion){
        return repository.findAll(paginacion).map(DatosListaTopico::new);
    }
*/

    public ResponseEntity<Page<DatosListaTopico>> listar(@PageableDefault(size=10, sort={"FechaDeCreacion"}) Pageable paginacion){
        var page = repository.findAll(paginacion).map(DatosListaTopico::new);
        return ResponseEntity.ok(page);
    }


    //ACTUALIZANDO TOPICOS
    @Transactional
    @PutMapping
/*
    public void actualizar(@RequestBody @Valid DatosActualizacionTopico datos) {
        var topico = repository.getReferenceById(datos.id());
        topico.actualizarInformaciones(datos);
    }
*/

    public ResponseEntity actualizar(@RequestBody @Valid DatosActualizacionTopico datos) {
        var topico = repository.getReferenceById(datos.id());
        topico.actualizarInformaciones(datos);

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }


    //ELIMINACION TOPICOS

    @Transactional
    @DeleteMapping("/{id}")
//    public void eliminar(@PathVariable Long id){
//        repository.deleteById(id);

//    }

    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Topico> optionalTopico = repository.findById(id);

        if (optionalTopico.isPresent()) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 sin contenido
        } else {
            return ResponseEntity.notFound().build(); // 404 si no existe
        }
    }


    //DETALLANDO TOPICO

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id){
        var topico= repository.getReferenceById(id);

       return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

}


