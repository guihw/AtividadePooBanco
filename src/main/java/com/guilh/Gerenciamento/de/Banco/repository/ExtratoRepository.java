package com.guilh.Gerenciamento.de.Banco.repository;

import com.guilh.Gerenciamento.de.Banco.model.Extrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExtratoRepository extends JpaRepository<Extrato, Long> {
}
