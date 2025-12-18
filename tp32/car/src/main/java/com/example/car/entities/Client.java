package com.example.car.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Client {
    private Long id; // Identifiant du client
    private String nom; // Nom du client
    private Integer age; // Âge du client
}
