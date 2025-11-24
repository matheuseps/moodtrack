package com.moodtrack.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ColaboradorDTO {

    @NotBlank(message = "Nome é obrigatório")
    public String nome;

    @Email(message = "Email inválido")
    public String email;

    public String cargo;
}
