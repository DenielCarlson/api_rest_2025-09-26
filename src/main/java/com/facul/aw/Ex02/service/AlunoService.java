package com.facul.aw.Ex02.service;

import com.facul.aw.Ex02.model.Aluno;
import com.facul.aw.Ex02.model.Curso;
import com.facul.aw.Ex02.repository.AlunoRepository;
import com.facul.aw.Ex02.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public List<Aluno> findAll() {
        return alunoRepository.findAll();
    }

    public Optional<Aluno> findById(Long id) {
        return alunoRepository.findById(id);
    }

    public Aluno save(Aluno aluno) {
        // garante que o curso exista
        if (aluno.getCurso() != null) {
            Optional<Curso> cursoOptional = cursoRepository.findById(aluno.getCurso().getId());
            cursoOptional.ifPresent(aluno::setCurso);
        }
        return alunoRepository.save(aluno);
    }

    public Optional<Aluno> update(Long id, Aluno alunoAtualizado) {
        return alunoRepository.findById(id).map(aluno -> {
            aluno.setName(alunoAtualizado.getName());
            aluno.setEmail(alunoAtualizado.getEmail());
            if (alunoAtualizado.getCurso() != null) {
                Optional<Curso> cursoOptional = cursoRepository.findById(alunoAtualizado.getCurso().getId());
                cursoOptional.ifPresent(aluno::setCurso);
            }
            return alunoRepository.save(aluno);
        });
    }

    public Optional<Aluno> deleteById(Long id) {
        Optional<Aluno> alunoOptional = alunoRepository.findById(id);
        alunoOptional.ifPresent(alunoRepository::delete);
        return alunoOptional;
    }
}
