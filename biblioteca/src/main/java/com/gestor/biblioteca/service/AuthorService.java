package com.gestor.bibliotecaPRO.service;

import com.gestor.bibliotecaPRO.dto.AuthorDTO;
import com.gestor.bibliotecaPRO.dto.request.AuthorRequest;
import com.gestor.bibliotecaPRO.model.Author;
import com.gestor.bibliotecaPRO.repository.AuthorRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    //POST
    public AuthorDTO createAuthor(AuthorRequest authorRequest) {
        //DTO-REQUEST --> ENTITY
        var authorEntity = new Author();
        authorEntity.setName(authorRequest.getName());

        //DB SAVE
        var saved = repository.save(authorEntity);

        //ENTITY -> DTO
        var autorDTO = new AuthorDTO();
        autorDTO.setId(saved.getId());
        autorDTO.setName(saved.getName());

        return autorDTO;
    }

}
