package com.moodtrack.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmocaoDTO {

    @NotBlank
    public String tipo;

    @NotNull
    @Min(1)
    @Max(5)
    public Integer intensidade;

    @NotNull
    public Long colaboradorId;
}
