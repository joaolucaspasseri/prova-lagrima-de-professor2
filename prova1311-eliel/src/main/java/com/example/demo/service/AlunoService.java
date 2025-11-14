package com.example.demo.service;

import com.example.demo.model.Aluno;
import com.example.demo.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.List;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public List<Aluno> encontrarTodosAlunos(){
        return alunoRepository.findAll();
    }

    public Aluno encontrarPorId(Long id){
        return alunoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aluno com ID: " + id + " não encontrado!"));
    }

    public Aluno cadastrarAluno(Aluno aluno){
        return alunoRepository.save(aluno);
    }

    public Aluno atualizarCadastro(Aluno aluno, Long id){
        Aluno novoAluno = alunoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aluno com ID: " + id + " não encontrado!"));

        novoAluno.setNome(aluno.getNome());
        novoAluno.setCurso(novoAluno.getCurso());
        novoAluno.setMatricula(novoAluno.getMatricula());
        novoAluno.setStatus(novoAluno.getStatus());

        return alunoRepository.save(novoAluno);
    }

    public void deletarAluno(Long id){
        alunoRepository.deleteById(id);
    }
}
