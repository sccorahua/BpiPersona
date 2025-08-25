package com.reto_tecnico.bpipersonas.repository;

import com.reto_tecnico.bpipersonas.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, String> {
}
