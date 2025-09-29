package br.com.cartify.user.entity;

import java.util.UUID;

public record UserResponseDTO(
        UUID userId,
        String fullName,
        String email,
        String address,
        String phoneNumber
){
    public UserResponseDTO(User user){
        this (
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getAddress(),
                user.getPhoneNumber()
        );
    }

}
