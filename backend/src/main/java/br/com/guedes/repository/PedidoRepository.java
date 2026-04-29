package br.com.guedes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.guedes.entity.Pedido;

/**
 * Repository Spring Data JPA responsável pelo acesso à respectiva tabela no MySQL.
 */
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
