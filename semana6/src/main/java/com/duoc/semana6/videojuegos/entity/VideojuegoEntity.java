package com.duoc.semana6.videojuegos.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "videojuegos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideojuegoEntity {

	@Id
	private int id;

	private String titulo;

	private int precio;

	private String plataforma;

	private boolean disponibilidad;
}
