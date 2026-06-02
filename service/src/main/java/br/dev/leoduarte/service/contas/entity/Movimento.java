package br.dev.leoduarte.service.contas.entity;

import br.dev.leoduarte.service.contas.entity.enumx.TipoMovimento;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "movimento")
@NoArgsConstructor
public class Movimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(value = EnumType.STRING)
    private TipoMovimento tipo;

    @Column(name = "valor")
    private BigDecimal valor;

    @Column(name = "data_movimento")
    private LocalDateTime dataMovimento;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "conta_origem")
    private Conta contaOrigem;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "conta_destino")
    private Conta contaDestino;

}
