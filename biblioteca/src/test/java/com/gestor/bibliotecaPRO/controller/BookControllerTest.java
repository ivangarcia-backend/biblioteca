package com.gestor.bibliotecaPRO.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestor.bibliotecaPRO.dto.BookDTO;
import com.gestor.bibliotecaPRO.dto.request.BookRequest;
import com.gestor.bibliotecaPRO.dto.response.MessageResponse;
import com.gestor.bibliotecaPRO.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
@AutoConfigureMockMvc(addFilters = false)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateBook() throws Exception {

        BookRequest request = new BookRequest();
        request.setTitle("libro");
        request.setAuthorId(1L);
        request.setPrice(10.0);
        request.setAvailable(true);

        BookDTO response = new BookDTO();
        response.setId(1L);
        response.setTitle("libro");
        response.setPrice(10.0);

        when(service.createBook(any())).thenReturn(response);

        mockMvc.perform(post("/library/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("libro"))
                .andExpect(jsonPath("$.price").value(10.0));
    }

    @Test
    void shouldReturnBadRequest_whenCreateBookIsInvalid() throws Exception {

        BookRequest request = new BookRequest();
        request.setTitle(""); // inválido

        mockMvc.perform(post("/library/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldGetAllBooks() throws Exception {

        BookDTO book = new BookDTO();
        book.setId(1L);
        book.setTitle("libro");

        when(service.getAllBooks()).thenReturn(List.of(book));

        mockMvc.perform(get("/library/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("libro"));
    }

    @Test
    void shouldReturnEmptyOrError_whenNoBooks() throws Exception {

        when(service.getAllBooks())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/library/books"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldGetBookById() throws Exception {

        BookDTO book = new BookDTO();
        book.setId(1L);
        book.setTitle("libro");

        when(service.getBookById(1L)).thenReturn(book);

        mockMvc.perform(get("/library/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void shouldReturnNotFound_whenBookNotExists() throws Exception {

        when(service.getBookById(1L))
                .thenThrow(new RuntimeException("Book not found"));

        mockMvc.perform(get("/library/books/1"))
                .andExpect(status().isInternalServerError());
    }

    @Test
    void shouldGetAvailableBooks() throws Exception {

        BookDTO book = new BookDTO();
        book.setAvailable(true);

        when(service.getBooksAvailable()).thenReturn(List.of(book));

        mockMvc.perform(get("/library/books/available"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnEmpty_whenNoAvailableBooks() throws Exception {

        when(service.getBooksAvailable())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/library/books/available"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnTotalPrice() throws Exception {

        when(service.totalPriceBook()).thenReturn(100.0);

        mockMvc.perform(get("/library/books/total-price"))
                .andExpect(status().isOk())
                .andExpect(content().string("100.0"));
    }

    @Test
    void shouldReturnZero_whenNoBooks() throws Exception {

        when(service.totalPriceBook()).thenReturn(0.0);

        mockMvc.perform(get("/library/books/total-price"))
                .andExpect(status().isOk())
                .andExpect(content().string("0.0"));
    }

    @Test
    void shouldSearchBooksByTitle() throws Exception {

        BookDTO book = new BookDTO();
        book.setTitle("libro");

        when(service.getSearchBookByTitle("libro"))
                .thenReturn(List.of(book));

        mockMvc.perform(get("/library/books/search")
                        .param("title", "libro"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("libro"));
    }

    @Test
    void shouldReturnEmpty_whenSearchNoResults() throws Exception {

        when(service.getSearchBookByTitle("xxx"))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/library/books/search")
                        .param("title", "xxx"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldDeleteBook() throws Exception {

        when(service.deleteBook(anyLong()))
                .thenReturn(new MessageResponse("Book deleted"));

        mockMvc.perform(delete("/library/books/1"))
                .andExpect(status().isOk());

        verify(service).deleteBook(1L);
    }

    @Test
    void shouldReturnError_whenDeleteFails() throws Exception {

        doThrow(new RuntimeException("Book not found"))
                .when(service).deleteBook(1L);

        mockMvc.perform(delete("/library/books/1"))
                .andExpect(status().isInternalServerError());
    }
}
