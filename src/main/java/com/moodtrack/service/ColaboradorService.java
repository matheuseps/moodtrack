package com.moodtrack.service;

import com.moodtrack.domain.Colaborador;
import com.moodtrack.repository.ColaboradorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ColaboradorService {

    @Inject
    ColaboradorRepository repo;

    public List<Colaborador> listarTodos() {
        return repo.listAll();
    }

    public Optional<Colaborador> buscarPorId(Long id) {
        return Optional.ofNullable(repo.findById(id));
    }

    public Colaborador salvar(Colaborador c) {
        repo.persist(c);
        return c;
    }

    public boolean deletar(Long id) {
        return repo.deleteById(id);
    }
}
