package br.com.guedes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.guedes.entity.Categoria;

/**
 * Repository Spring Data JPA responsável pelo acesso à respectiva tabela no MySQL.
 */
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
