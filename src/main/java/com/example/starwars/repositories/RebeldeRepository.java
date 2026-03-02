package com.example.starwars.repositories;

import com.example.starwars.domain.rebelde.Rebelde;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RebeldeRepository extends JpaRepository<Rebelde,UUID> {
}
