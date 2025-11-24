package com.moodtrack.repository;

import com.moodtrack.domain.Emocao;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EmocaoRepository implements PanacheRepository<Emocao> {
}
