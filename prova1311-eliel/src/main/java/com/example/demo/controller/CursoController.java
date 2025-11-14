package com.example.demo.controller;

import com.example.demo.model.Curso;
import com.example.demo.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CursoController {

    @Autowired
    private CursoService cursoService;



    @PostMapping
    public Curso criarCurso(@RequestBody Curso curso){
        return cursoService.cadastrarCurso(curso);

    }

    @GetMapping
    public Curso buscarCurso(){
        return cursoService.listarTodosCursos();
    }
    @GetMapping("/{id}")
    public Curso buscarId(@PathVariable Long id){
        return cursoService.listarCursoPorId(id);
    }

    @PutMapping("/{id}")
    public Curso mudarCurso(@RequestBody Curso curso, @PathVariable Long id){
        return cursoService.atualizarCurso(curso, id);

    }

    @DeleteMapping("/{id}")
    public void deletarCurso(@PathVariable Long id){
        cursoService.deletarCurso(id);
    }



}
