package com.duoc.semana6.videojuegos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.duoc.semana6.videojuegos.entity.VideojuegoEntity;

@Repository
public interface VideojuegoRepository extends JpaRepository<VideojuegoEntity, Integer> {

}
