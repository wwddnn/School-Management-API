package com.warley.school.repositories;

import com.warley.school.entities.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TurmaRepository extends JpaRepository<Turma, Long> {

    List<Turma> findByAtivoTrue();

    Optional<Turma> findByIdAndAtivoTrue(Long id);

    boolean existsByCodigo(String codigo);

    List<Turma> findByAnoLetivoAndAtivoTrue(Integer anoLetivo);


}
