package com.example.demo.dto;

public record AccountDto(
        Long id,
        String accountHolderName,
        double balance
) {
}
