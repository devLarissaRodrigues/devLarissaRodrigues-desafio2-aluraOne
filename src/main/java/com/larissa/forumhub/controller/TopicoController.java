package com.larissa.forumhub.controller;

import com.larissa.forumhub.domain.Topico;
import com.larissa.forumhub.repository.TopicoRepository;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Topico cadastrar(@RequestBody Topico dados){

        if(repository.existsByTituloAndMensagem(dados.getTitulo(), dados.getMensagem())){
            throw new RuntimeException("Tópico duplicado");
        }

        dados.setDataCriacao(LocalDateTime.now());
        dados.setStatus("ABERTO");

        return repository.save(dados);
    }

    @GetMapping
    public List<Topico> listar(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico detalhar(@PathVariable Long id){
        return repository.findById(id)
                .orElseThrow();
    }

    @PutMapping("/{id}")
    public Topico atualizar(@PathVariable Long id, @RequestBody Topico dados){

        Topico topico = repository.findById(id).orElseThrow();

        topico.setTitulo(dados.getTitulo());
        topico.setMensagem(dados.getMensagem());
        topico.setAutor(dados.getAutor());
        topico.setCurso(dados.getCurso());

        return repository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){
        repository.deleteById(id);
    }
}