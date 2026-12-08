package br.edu.nassau.api_cursos.service;

import br.edu.nassau.api_cursos.entity.Curso;
import br.edu.nassau.api_cursos.repository.CursoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    public Curso buscarPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Curso não encontrado com ID: " + id
                ));
    }

    public Curso salvar(Curso curso) {
        return cursoRepository.save(curso);
    }

    public Curso atualizar(Long id, Curso curso) {
        Curso cursoExistente = buscarPorId(id);

        cursoExistente.setNome(curso.getNome());
        cursoExistente.setDescricao(curso.getDescricao());
        cursoExistente.setCargaHoraria(curso.getCargaHoraria());
        cursoExistente.setModalidade(curso.getModalidade());

        return cursoRepository.save(cursoExistente);
    }

    public void excluir(Long id) {
        Curso curso = buscarPorId(id);
        cursoRepository.delete(curso);
    }
}