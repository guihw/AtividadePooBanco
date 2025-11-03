package com.guilh.Gerenciamento.de.Banco.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Entity
public class Conta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal saldo;

    @Enumerated(EnumType.STRING)
    private TipoConta tipoConta;

    private BigDecimal limiteCredito;

    private double jurosPorcentagem;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @OneToMany(mappedBy = "conta")
    private List<Operacao> operacoes;

    @OneToMany(mappedBy = "extrato")
    private List<Extrato> extratos;
}
