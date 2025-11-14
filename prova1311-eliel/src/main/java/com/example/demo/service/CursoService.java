package com.example.demo.service;

import com.example.demo.model.Curso;
import com.example.demo.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> listarTodosCursos(){
        return cursoRepository.findAll();
    }

    public Curso listarCursoPorId(Long id){
        return cursoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso com o ID: " + id + " não encontrado!"));
    }

    public Curso cadastrarCurso(Curso curso){
        return cursoRepository.save(curso);
    }

    public Curso atualizarCurso(Curso curso, Long id){
        Curso novoCurso = cursoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso com o ID: \" + id + \" não encontrado!"));

        novoCurso.setNome(novoCurso.getNome());
        novoCurso.setCargaHoraria(novoCurso.getCargaHoraria());
        novoCurso.setAlunos(novoCurso.getAlunos());

        return cursoRepository.save(novoCurso);
    }

    public void deletarCurso(Long id){
        cursoRepository.deleteById(id);
    }
}
