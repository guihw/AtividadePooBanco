package com.guilh.Gerenciamento.de.Banco.repository;

import com.guilh.Gerenciamento.de.Banco.model.Conta;
import com.guilh.Gerenciamento.de.Banco.model.TipoConta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContaRepository extends JpaRepository<Conta, Long> {
    boolean existsByClienteIdAndTipoConta(Long id, TipoConta tipoConta);
}
