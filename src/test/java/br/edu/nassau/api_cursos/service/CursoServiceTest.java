
package br.edu.nassau.api_cursos.service;

import br.edu.nassau.api_cursos.entity.Curso;
import br.edu.nassau.api_cursos.repository.CursoRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CursoServiceTest {

    @Mock
    private CursoRepository repository;

    @InjectMocks
    private CursoService cursoService;

    // SUCESSO 1: listar cursos
    @Test
    void deveListarTodosOsCursos() {
        List<Curso> cursos = Arrays.asList(
            new Curso("Java", "Programacao Java", 40, "EAD"),
            new Curso("Python", "Programacao Python", 30, "Presencial")
        );

        when(repository.findAll()).thenReturn(cursos);

        List<Curso> resultado = cursoService.listarTodos();

        assertEquals(2, resultado.size());
        verify(repository).findAll();
    }

    // SUCESSO 2: buscar curso por ID
    @Test
    void deveBuscarCursoPorId() {
        Curso curso = new Curso(
            "Java", "Programacao Java", 40, "EAD"
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(curso));

        Curso resultado = cursoService.buscarPorId(1L);

        assertEquals("Java", resultado.getNome());
        verify(repository).findById(1L);
    }

    // ERRO 1: buscar curso inexistente
    @Test
    void deveLancarErroQuandoCursoNaoExistir() {
        when(repository.findById(99L))
            .thenReturn(Optional.empty());

        ResponseStatusException erro = assertThrows(
            ResponseStatusException.class,
            () -> cursoService.buscarPorId(99L)
        );

        assertEquals(
            HttpStatus.NOT_FOUND,
            erro.getStatusCode()
        );

        verify(repository).findById(99L);
    }

    // SUCESSO 3: salvar curso
    @Test
    void deveSalvarCurso() {
        Curso curso = new Curso(
            "Java", "Programacao Java", 40, "EAD"
        );

        when(repository.save(curso)).thenReturn(curso);

        Curso resultado = cursoService.salvar(curso);

        assertEquals("Java", resultado.getNome());
        verify(repository).save(curso);
    }

    // SUCESSO 4: atualizar curso
    @Test
    void deveAtualizarCurso() {
        Curso cursoExistente = new Curso(
            "Java", "Descricao antiga", 20, "EAD"
        );

        Curso dadosAtualizados = new Curso(
            "Spring Boot", "Descricao nova", 60, "Presencial"
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(cursoExistente));

        when(repository.save(cursoExistente))
            .thenReturn(cursoExistente);

        Curso resultado = cursoService.atualizar(
            1L, dadosAtualizados
        );

        assertEquals("Spring Boot", resultado.getNome());
        assertEquals("Descricao nova", resultado.getDescricao());
        assertEquals(60, resultado.getCargaHoraria());
        assertEquals("Presencial", resultado.getModalidade());

        verify(repository).save(cursoExistente);
    }

    // ERRO 2: tentar atualizar curso inexistente
    @Test
    void deveLancarErroAoAtualizarCursoInexistente() {
        Curso dadosAtualizados = new Curso(
            "Spring Boot", "Curso atualizado", 60, "EAD"
        );

        when(repository.findById(99L))
            .thenReturn(Optional.empty());

        ResponseStatusException erro = assertThrows(
            ResponseStatusException.class,
            () -> cursoService.atualizar(99L, dadosAtualizados)
        );

        assertEquals(
            HttpStatus.NOT_FOUND,
            erro.getStatusCode()
        );

        verify(repository, never()).save(any(Curso.class));
    }

    // SUCESSO 5: excluir curso
    @Test
    void deveExcluirCurso() {
        Curso curso = new Curso(
            "Java", "Programacao Java", 40, "EAD"
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(curso));

        cursoService.excluir(1L);

        verify(repository).findById(1L);
        verify(repository).delete(curso);
    }
}

