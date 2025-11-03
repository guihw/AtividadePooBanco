package com.guilh.Gerenciamento.de.Banco.repository;

import com.guilh.Gerenciamento.de.Banco.model.Operacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OperacaoRepository extends JpaRepository<Operacao, Long> {
}
