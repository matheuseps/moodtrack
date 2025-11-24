package com.moodtrack.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "EMOCAO")
public class Emocao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "colaborador_id", nullable = false)
    private Colaborador colaborador;

    @NotBlank
    private String tipo;

    @Min(1)
    @Max(5)
    private int intensidade;

    @Column(name = "data_registro")
    private LocalDateTime dataRegistro = LocalDateTime.now();

    @Column(name = "feedback")
    private String feedbackGerado;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Colaborador getColaborador() { return colaborador; }
    public void setColaborador(Colaborador colaborador) { this.colaborador = colaborador; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getIntensidade() { return intensidade; }
    public void setIntensidade(int intensidade) { this.intensidade = intensidade; }

    public LocalDateTime getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(LocalDateTime dataRegistro) { this.dataRegistro = dataRegistro; }

    public String getFeedbackGerado() { return feedbackGerado; }
    public void setFeedbackGerado(String feedbackGerado) { this.feedbackGerado = feedbackGerado; }
}
