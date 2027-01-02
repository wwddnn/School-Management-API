package com.warley.school.services;

import com.warley.school.dto.TurmaDTO;
import com.warley.school.entities.Turma;
import com.warley.school.repositories.TurmaRepository;
import com.warley.school.services.exceptions.DuplicateCodigoException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class TurmaService {

    @Autowired
    private TurmaRepository repository;

    @Transactional
    public TurmaDTO insert(TurmaDTO dto) {
        Turma entity = new Turma();

        String codigo = normalizeCodigo(dto.getCodigo());
        if (repository.existsByCodigo(codigo)) {
            throw new DuplicateCodigoException("Esse código já existe");
        }

        entity.setCodigo(codigo);

        entity.setNome(dto.getNome());
        entity.setAnoLetivo(dto.getAnoLetivo());
        entity.setTurno(dto.getTurno());
        entity.setAtivo(true);

        entity = repository.save(entity);

        return new TurmaDTO(entity);
    }

    //metodo auxilior para normalizar o código da Turma
    private String normalizeCodigo(String codigo) {
        if(codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("O código da turma é obrigatório");
        }
        //padronizar letras maiúsculas para o código da turma
        return codigo.trim().toUpperCase(Locale.ROOT);
    }
}
