package com.gestor.bibliotecaPRO.service;

import com.gestor.bibliotecaPRO.dto.AuthorDTO;
import com.gestor.bibliotecaPRO.dto.request.AuthorRequest;
import com.gestor.bibliotecaPRO.model.Author;
import com.gestor.bibliotecaPRO.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository repository;

    @InjectMocks
    private AuthorService service;

    @Test
    void shouldCreateAuthor() {

        // GIVEN
        AuthorRequest request = new AuthorRequest();
        request.setName("autor");

        Author saved = new Author();
        saved.setId(1L);
        saved.setName("autor");

        when(repository.save(any(Author.class)))
                .thenReturn(saved);

        // WHEN
        AuthorDTO result = service.createAuthor(request);

        // THEN
        assertEquals(1L, result.getId());
        assertEquals("autor", result.getName());

        verify(repository).save(any(Author.class));
    }

    @Test
    void shouldThrowException_whenRepositoryFails() {

        AuthorRequest request = new AuthorRequest();
        request.setName("autor");

        when(repository.save(any(Author.class)))
                .thenThrow(new RuntimeException("DB error"));

        assertThrows(RuntimeException.class,
                () -> service.createAuthor(request));
    }
}
