package br.dev.leoduarte.service.contas.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static br.dev.leoduarte.service.contas.entity.enumx.TipoMovimento.CREDITO;
import static br.dev.leoduarte.service.contas.entity.enumx.TipoMovimento.DEBITO;

@Getter
@Setter
@Entity
@Table(name = "conta")
@NoArgsConstructor
public class Conta {

    @Id
    private Long id;

    @Column(name = "correntista")
    private String nome;

    @Column(name = "saldo_inicial")
    private BigDecimal saldoInicial;

    @Column(name = "saldo_atual")
    private BigDecimal saldoAtual;

    @OneToMany(mappedBy = "contaDestino", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Movimento> movimentacoes = new ArrayList<>();

    public void debitar(BigDecimal valor, Conta contaDestino) {
        Movimento lancamentoContaOrigem = new Movimento();

        lancamentoContaOrigem.setTipo(DEBITO);
        lancamentoContaOrigem.setValor(valor);
        lancamentoContaOrigem.setDataMovimento(LocalDateTime.now());
        lancamentoContaOrigem.setContaOrigem(this);
        lancamentoContaOrigem.setContaDestino(contaDestino);

        this.movimentacoes.add(lancamentoContaOrigem);
        this.saldoAtual = this.saldoAtual.subtract(valor);
    }

    public void creditar(BigDecimal valor, Conta contaOrigem) {
        Movimento lancamentoContaDestino = new Movimento();

        lancamentoContaDestino.setTipo(CREDITO);
        lancamentoContaDestino.setValor(valor);
        lancamentoContaDestino.setDataMovimento(LocalDateTime.now());
        lancamentoContaDestino.setContaOrigem(contaOrigem);
        lancamentoContaDestino.setContaDestino(this);

        this.movimentacoes.add(lancamentoContaDestino);
        this.saldoAtual = this.saldoAtual.add(valor);
    }

    public boolean possuiSaldoParaTransferir(BigDecimal valor) {
        if (saldoAtual == null) {
            saldoAtual = saldoInicial;
            return saldoAtual.compareTo(valor) >= 0;
        }

        return saldoAtual.compareTo(valor) >= 0;
    }

}
