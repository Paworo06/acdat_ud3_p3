package com.paworo.prueba_api.repository;

import com.paworo.prueba_api.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}