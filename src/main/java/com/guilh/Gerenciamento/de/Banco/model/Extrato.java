package com.guilh.Gerenciamento.de.Banco.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Extrato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime data;

    private BigDecimal saldoInicial;

    private BigDecimal saldoFinal;

    @ManyToOne
    @JoinColumn(name = "id_conta")
    private Conta conta;
}
