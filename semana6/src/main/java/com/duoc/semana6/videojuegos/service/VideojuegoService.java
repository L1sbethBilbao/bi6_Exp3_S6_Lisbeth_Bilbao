package com.duoc.semana6.videojuegos.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.duoc.semana6.videojuegos.dto.VideojuegoResponseDTO;
import com.duoc.semana6.videojuegos.entity.VideojuegoEntity;
import com.duoc.semana6.videojuegos.repository.VideojuegoRepository;

import jakarta.annotation.PostConstruct;

@Service
public class VideojuegoService {

	/**
	 * Catálogo temporal en memoria (actividad formativa). La interfaz {@link VideojuegoRepository}
	 * queda lista para migrar la persistencia a JPA/H2 u Oracle sin rediseñar capas.
	 */
	private final ArrayList<VideojuegoEntity> catalogo = new ArrayList<>();

	private final VideojuegoRepository videojuegoRepository;

	private final Environment environment;

	public VideojuegoService(VideojuegoRepository videojuegoRepository, Environment environment) {
		this.videojuegoRepository = videojuegoRepository;
		this.environment = environment;
	}

	@PostConstruct
	void poblarCatalogo() {
		catalogo.add(new VideojuegoEntity(1, "The Legend of Zelda: Tears of the Kingdom", 59990, "Nintendo Switch", true));
		catalogo.add(new VideojuegoEntity(2, "God of War Ragnarök", 49990, "PlayStation 5", true));
		catalogo.add(new VideojuegoEntity(3, "Halo Infinite", 39990, "Xbox Series X|S", false));
		catalogo.add(new VideojuegoEntity(4, "Elden Ring", 44990, "PC", true));
		catalogo.add(new VideojuegoEntity(5, "Mario Kart 8 Deluxe", 54990, "Nintendo Switch", true));

		if (environment.matchesProfiles("h2")) {
			videojuegoRepository.saveAll(new ArrayList<>(catalogo));
		}
	}

	public List<VideojuegoResponseDTO> listarVideojuegos() {
		return catalogo.stream().map(this::toDTO).toList();
	}

	public VideojuegoResponseDTO buscarVideojuegoPorId(int id) {
		return catalogo.stream()
				.filter(v -> v.getId() == id)
				.findFirst()
				.map(this::toDTO)
				.orElse(null);
	}

	public List<VideojuegoResponseDTO> buscarVideojuegoPorTitulo(String titulo) {
		if (titulo == null || titulo.isBlank()) {
			return List.of();
		}
		String filtro = titulo.toLowerCase(Locale.ROOT);
		return catalogo.stream()
				.filter(v -> v.getTitulo() != null && v.getTitulo().toLowerCase(Locale.ROOT).contains(filtro))
				.map(this::toDTO)
				.toList();
	}

	public List<VideojuegoResponseDTO> listarVideojuegosPorPlataforma(String plataforma) {
		if (plataforma == null || plataforma.isBlank()) {
			return List.of();
		}
		String filtro = plataforma.toLowerCase(Locale.ROOT);
		return catalogo.stream()
				.filter(v -> v.getPlataforma() != null && v.getPlataforma().toLowerCase(Locale.ROOT).equals(filtro))
				.map(this::toDTO)
				.toList();
	}

	private VideojuegoResponseDTO toDTO(VideojuegoEntity entity) {
		return new VideojuegoResponseDTO(
				entity.getId(),
				entity.getTitulo(),
				entity.getPrecio(),
				entity.getPlataforma(),
				entity.isDisponibilidad());
	}
}
