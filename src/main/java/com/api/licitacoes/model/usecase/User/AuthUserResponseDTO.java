package com.api.licitacoes.model.usecase.User;

public record AuthUserResponseDTO(String access_token, Long expires_in) {
}
