package com.francisco.SpringSecurity.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record RegisterUserRequest(@NotEmpty(message = "Nome é Obrigatório") String name,
                                  @NotEmpty(message = "Email é Obrigatório") String email,
                                  @NotEmpty(message = "Senha é Obrigatório") String password)
{

}
