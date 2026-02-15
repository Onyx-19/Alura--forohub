package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.model.topicos.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping ("/topicos")
public class TopicosController {

    @Autowired
    private TopicosRepository repository;

    @Autowired
    private CreacionTopico creacion;

    @PostMapping
    public ResponseEntity crearTopico(@RequestBody @Valid DatosCreacionTopico datos){
        var topico = creacion.creacion(datos);
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    
    @GetMapping
    public ResponseEntity listarTopicos () {
        var lista = repository.findAll().stream()
                .map(DatosDetalleTopico::new)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> obtenerTopicoPorId(@PathVariable Long id){
        var topico = repository.findById(id);

        if (topico.isPresent()){
            return ResponseEntity.ok(new DatosDetalleTopico(topico.get()));
        }
        return ResponseEntity.notFound().build();
    }


    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosDetalleTopico> actualizarTopico(@PathVariable Long id, @RequestBody DatosActualizarTopicos datos){

        var buscarTopico = repository.findById(id);

        if (buscarTopico.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        var topico = buscarTopico.get();
        
        if(datos.titulo() != null){
            topico.setTitulo(datos.titulo());
        }
        if(datos.mensaje() != null){
            topico.setMensaje(datos.mensaje());
        }
        if(datos.curso() != null){
            topico.setCurso(datos.curso());
        }
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }


    @DeleteMapping ("/{id}")
    public ResponseEntity<DatosDetalleTopico> eliminarTopico(@PathVariable Long id) {
        var eliminado = repository.findById(id);

        if (eliminado.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}