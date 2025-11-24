package com.moodtrack.service;

import com.moodtrack.domain.Emocao;
import com.moodtrack.domain.Colaborador;
import com.moodtrack.repository.EmocaoRepository;
import com.moodtrack.repository.ColaboradorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class EmocaoService {

    @Inject
    EmocaoRepository emocaoRepo;

    @Inject
    ColaboradorRepository colabRepo;

    public List<Emocao> listarTodos() {
        return emocaoRepo.listAll();
    }

    public Optional<Emocao> buscarPorId(Long id) {
        return Optional.ofNullable(emocaoRepo.findById(id));
    }

    public Emocao salvar(Emocao e, Long colaboradorId) {
        Colaborador c = colabRepo.findById(colaboradorId);
        if (c == null) throw new IllegalArgumentException("Colaborador não encontrado");
        e.setColaborador(c);

        switch(e.getIntensidade()) {
            case 5: e.setFeedbackGerado("Excelente! Muito positivo!"); break;
            case 4: e.setFeedbackGerado("Bom! Continue assim."); break;
            case 3: e.setFeedbackGerado("Neutro, observe oportunidades de melhoria."); break;
            default: e.setFeedbackGerado("Alerta! Precisa de atenção da equipe."); break;
        }

        emocaoRepo.persist(e);
        return e;
    }

    public boolean deletar(Long id) {
        return emocaoRepo.deleteById(id);
    }
}
