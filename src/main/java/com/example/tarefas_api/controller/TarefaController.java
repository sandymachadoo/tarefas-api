package com.example.tarefas_api.controller;

import com.example.tarefas_api.model.Tarefa;
import com.example.tarefas_api.repository.TarefaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Tarefa criar(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Tarefa> buscar(@PathVariable Long id) {
        return repository.findById(id);
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        Tarefa t = repository.findById(id).orElse(null);
        if (t != null) {
            t.setNome(tarefa.getNome());
            t.setDataEntrega(tarefa.getDataEntrega());
            t.setResponsavel(tarefa.getResponsavel());
            return repository.save(t);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
