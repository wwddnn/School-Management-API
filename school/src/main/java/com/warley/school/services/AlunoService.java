package com.warley.school.services;

import com.warley.school.dto.AlunoDTO;
import com.warley.school.entities.Aluno;
import com.warley.school.repositories.AlunoRepository;
import com.warley.school.services.exceptions.DuplicateEmailException;
import com.warley.school.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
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

        String email = normalizeEmail(dto.getEmail());
        if (email != null && repository.existsByEmail(email)) {
                throw new DuplicateEmailException("Já existe um aluno cadastrado com o email: " + email);
        };
        entity.setEmail(email);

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

    @Transactional(readOnly = true)
    public AlunoDTO findById(Long id) {
        Aluno entity = repository.findByIdAndAtivoTrue(id).orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado para o id: " + id));
        return new AlunoDTO(entity);
    }

    @Transactional
    public AlunoDTO update(Long id, AlunoDTO dto) {
        Aluno entity = repository.findByIdAndAtivoTrue(id).orElseThrow(()-> new ResourceNotFoundException("Aluno não encontrado para o id: " + id));

        String email = normalizeEmail(dto.getEmail());
        if(email != null && repository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateEmailException("Já existe um aluno cadastrado com o email: " + email);
        }
        entity.setEmail(email);

        entity.setNome(dto.getNome());
        entity.setDataNascimento(dto.getDataNascimento());

        return new AlunoDTO(entity);
    }

    @Transactional
    public void delete(Long id) {
         Aluno entity = repository.findByIdAndAtivoTrue(id).orElseThrow(()-> new ResourceNotFoundException("Não foi possível encontrar o aluno para o id: " + id));
            //utilizado dirty checking, sem precisar chamar o save()
         entity.setAtivo(false);

    }

    //metodo auxilior para normalizar o email //metodo privado e usado por insert() e update() dentro do AlunoService
    private String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            return null; //tudo ok o email estar ausente não precisa lançar uma exceção aqui //lembrar que o email é opcional //encerra o metodo aqui caso o valor seja null ou em branco //early return
        }
        return email.trim().toLowerCase(Locale.ROOT);
    }


}
