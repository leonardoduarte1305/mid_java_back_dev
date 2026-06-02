package br.dev.leoduarte.service.contas.repository;

import br.dev.leoduarte.service.contas.entity.Conta;
import br.dev.leoduarte.service.contas.entity.Movimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContasRepository extends JpaRepository<Conta, Long> {

    @Query("SELECT c.movimentacoes FROM Conta c WHERE c.id = :id")
    Optional<List<Movimento>> findMovimentacoesByContaId(Long id);

}
