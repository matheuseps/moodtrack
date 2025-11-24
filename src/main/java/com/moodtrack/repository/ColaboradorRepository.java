package com.moodtrack.repository;

import com.moodtrack.domain.Colaborador;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ColaboradorRepository implements PanacheRepository<Colaborador> {
}
