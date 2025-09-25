package br.com.cartify.user;

import java.util.UUID;

public record UserResponseDTO(
        UUID userId,
        String fullName,
        String email,
        String address,
        String phoneNumber
){
}
