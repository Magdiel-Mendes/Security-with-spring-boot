package br.com.magsecurity.controller.dto;

public record LoginResponse(String accessToken, Long expiresIn) {
}
