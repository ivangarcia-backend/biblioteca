package com.gestor.bibliotecaPRO.controller;

import com.gestor.bibliotecaPRO.dto.AuthorDTO;
import com.gestor.bibliotecaPRO.dto.request.AuthorRequest;
import com.gestor.bibliotecaPRO.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/library/books")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    //POST
    @PostMapping("/author")
    public AuthorDTO create(@Valid @RequestBody AuthorRequest authorRequest) {
        return service.createAuthor(authorRequest);
    }
}
