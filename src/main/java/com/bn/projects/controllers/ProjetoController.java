package com.bn.projects.controllers;

import com.bn.projects.models.ProjetoModel;
import com.bn.projects.services.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService projetoService;

    @GetMapping
    public ResponseEntity<List<ProjetoModel>> procurarTodos(){
        List<ProjetoModel> request = projetoService.findAll();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ProjetoModel>> procurarPorId(@PathVariable Long id){
        Optional<ProjetoModel> request = projetoService.procurarPorId(id);
        return ResponseEntity.ok().body(request);
    }

    @PostMapping
    public ResponseEntity<ProjetoModel> adicionarProjeto(@RequestBody ProjetoModel projetoModel){
        ProjetoModel request = projetoService.salvarProjeto(projetoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").
                buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    /*
    @PutMapping("/{id}")
    public ResponseEntity<ProjetoModel> atualizarProjeto(@PathVariable Long id, @RequestBody ProjetoModel projetoModel){
        ProjetoModel request = projetoService.atualizarProjeto(id, projetoModel);
        return ResponseEntity.ok().body(request);
    }
     */

    @DeleteMapping("/{id}")
    public ResponseEntity<?> removerProjeto(@PathVariable Long id){
        projetoService.deletarProjeto(id);
        return ResponseEntity.noContent().build();
    }
}
