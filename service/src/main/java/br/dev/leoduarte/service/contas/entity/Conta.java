package br.dev.leoduarte.service.contas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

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

}
