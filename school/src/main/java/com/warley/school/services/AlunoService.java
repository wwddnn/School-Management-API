package com.warley.school.services;

import com.warley.school.dto.AlunoDTO;
import com.warley.school.entities.Aluno;
import com.warley.school.repositories.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository repository;

    @Transactional
    public AlunoDTO insert(AlunoDTO dto) {
        Aluno entity = new Aluno();

        entity.setMatricula(UUID.randomUUID().toString());
        entity.setNome(dto.getNome());
        entity.setDataNascimento(dto.getDataNascimento());
        entity.setEmail(dto.getEmail());
        entity.setAtivo(true);

        entity = repository.save(entity);

        return new AlunoDTO(entity);
    }

    @Transactional(readOnly = true)
    public List<AlunoDTO> findByAtivoTrue() {
        List<Aluno> list = repository.findByAtivoTrue();
        List<AlunoDTO> listDTO = list.stream().map(x -> new AlunoDTO(x)).toList();

        return listDTO;
    }

}
