package com.example.starwars.domain.localizacao;

import com.example.starwars.domain.rebelde.Rebelde;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Embeddable
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Localizacao {

    private String nome;
    private double latitude;
    private double longitude;

}
