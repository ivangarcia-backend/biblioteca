package com.gestor.bibliotecaPRO.controller;

import com.gestor.bibliotecaPRO.dto.BookDTO;
import com.gestor.bibliotecaPRO.dto.request.BookRequest;
import com.gestor.bibliotecaPRO.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/library/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    //POST
    @PostMapping
    public BookDTO create(@Valid @RequestBody BookRequest bookRequest) {
        return service.createBook(bookRequest);
    }

    //GETTERS
    @GetMapping
    public List<BookDTO> getAllBooks() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookDTO getBookById(@PathVariable Long id) {
        return service.getBookById(id);
    }


    @GetMapping("/available")
    public List<BookDTO> getBooksAvailable() {
        return service.getBooksAvailable();
    }

    @GetMapping("/total-price")
    public Double totalPriceBook() {
        return service.totalPriceBook();
    }

    @GetMapping("/search")
    public List<BookDTO> getSearchBookByTitle(@RequestParam String title) {
        return service.getSearchBookByTitle(title);
    }

    //DELETE
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
    }


}
