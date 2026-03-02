package com.example.starwars.domain.rebelde;

import com.example.starwars.domain.localizacao.Localizacao;
import com.example.starwars.domain.inventario.Inventario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "rebelde")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Rebelde {

    @Id
    @GeneratedValue
    private UUID id;

    private String nome;
    private int idade;
    private String genero;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "nome", column = @Column(name = "base_nome")),
            @AttributeOverride(name = "latitude", column = @Column(name = "base_latitude")),
            @AttributeOverride(name = "longitude", column = @Column(name = "base_longitude"))
    })
    private Localizacao localizacao;

    @Embedded
    private Inventario inventario;

    private boolean traidor;
    private int denuncias;

}
