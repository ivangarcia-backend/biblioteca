package com.gestor.bibliotecaPRO.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestor.bibliotecaPRO.dto.AuthorDTO;
import com.gestor.bibliotecaPRO.dto.request.AuthorRequest;
import com.gestor.bibliotecaPRO.service.AuthorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(AuthorController.class)
class AuthorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthorService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateAuthor() throws Exception {

        // GIVEN
        AuthorRequest request = new AuthorRequest();
        request.setName("autor");

        AuthorDTO response = new AuthorDTO();
        response.setId(1L);
        response.setName("autor");

        when(service.createAuthor(any(AuthorRequest.class)))
                .thenReturn(response);

        // WHEN + THEN
        mockMvc.perform(post("/library/books/author")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("autor"));
    }

    @Test
    void shouldReturnBadRequest_whenAuthorIsInvalid() throws Exception {

        // GIVEN (request inválido)
        AuthorRequest request = new AuthorRequest();
        request.setName(""); // inválido por @Valid

        // WHEN + THEN
        mockMvc.perform(post("/library/books/author")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}

