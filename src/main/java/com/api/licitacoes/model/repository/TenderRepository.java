package com.api.licitacoes.model.repository;

import com.api.licitacoes.model.entity.Tender;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TenderRepository extends JpaRepository<Tender, UUID> {
}
