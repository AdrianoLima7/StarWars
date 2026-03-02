package com.example.starwars.domain.inventario;

import com.example.starwars.domain.rebelde.Rebelde;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Inventario {

    private int arma;
    private int municao;
    private int agua;
    private int comida;

}
