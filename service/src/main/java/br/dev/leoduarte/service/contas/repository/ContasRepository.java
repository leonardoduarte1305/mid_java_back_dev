package br.dev.leoduarte.service.contas.repository;

import br.dev.leoduarte.service.contas.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContasRepository extends JpaRepository<Conta, Long> {
}
