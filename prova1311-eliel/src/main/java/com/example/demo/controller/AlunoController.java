package com.example.demo.controller;

import com.example.demo.model.Aluno;
import com.example.demo.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

public class AlunoController {
        @Autowired
        private AlunoService alunoService;



        @PostMapping
        public Aluno criarAluno(@RequestBody Aluno aluno){
            return alunoService.cadastrarAluno(aluno);

        }

        @GetMapping
        public Aluno buscarId(@PathVariable Long id){
            return alunoService.encontrarPorId(id);
        }

        @PutMapping("/{id}")
        public Aluno mudarAluno(@RequestBody Aluno aluno, @PathVariable Long id){
            return alunoService.atualizarCadastro(aluno, id);

        }


        @DeleteMapping
        public void deletarAluno(@PathVariable Long id){
            alunoService.deletarAluno(id);
        }



    }

}
