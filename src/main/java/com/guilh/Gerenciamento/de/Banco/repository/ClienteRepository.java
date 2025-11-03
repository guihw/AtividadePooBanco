package com.guilh.Gerenciamento.de.Banco.repository;

import com.guilh.Gerenciamento.de.Banco.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
