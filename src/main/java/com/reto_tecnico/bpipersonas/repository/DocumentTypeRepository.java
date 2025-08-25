package com.reto_tecnico.bpipersonas.repository;

import com.reto_tecnico.bpipersonas.entity.DocumentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentTypeRepository extends JpaRepository<DocumentType, Long> {
}
