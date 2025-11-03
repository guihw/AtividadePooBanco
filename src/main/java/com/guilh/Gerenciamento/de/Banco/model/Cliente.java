package com.guilh.Gerenciamento.de.Banco.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String cpf;
    
    private String endereco;

    private String telefone;

    @OneToMany(mappedBy = "cliente")
    private List<Conta> contas;
}
