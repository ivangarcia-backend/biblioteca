package com.gestor.bibliotecaPRO.service;

import com.gestor.bibliotecaPRO.dto.BookDTO;
import com.gestor.bibliotecaPRO.dto.request.BookRequest;
import com.gestor.bibliotecaPRO.dto.response.MessageResponse;
import com.gestor.bibliotecaPRO.exception.AuthorNotFoundException;
import com.gestor.bibliotecaPRO.exception.BookByIdNotFoundException;
import com.gestor.bibliotecaPRO.exception.BookByTitleNotFoundException;
import com.gestor.bibliotecaPRO.model.Book;
import com.gestor.bibliotecaPRO.repository.AuthorRepository;
import com.gestor.bibliotecaPRO.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    //--CONVERTERS--
    private BookDTO entityToDTO(Book book) {
        var dto = new BookDTO();

        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthorId(book.getAuthor().getId());
        dto.setAuthorName(book.getAuthor().getName());
        dto.setAvailable(book.isAvailable());
        dto.setPrice(book.getPrice());

        return dto;
    }

    //POST
    public BookDTO createBook(BookRequest bookRequest) {
        //FIND AUTHOR IN DB
        var author = authorRepository.findById(bookRequest.getAuthorId())
                .orElseThrow(() -> new AuthorNotFoundException(bookRequest.getAuthorId()));

        //DTO-REQUEST --> ENTITY
        var book = Book.builder()
                .title(bookRequest.getTitle())
                .available(bookRequest.isAvailable())
                .author(author)
                .price(bookRequest.getPrice())
                .build();

        //DB SAVE
        var saved = bookRepository.save(book);

        //ENTITY -> DTO
        return entityToDTO(saved);
    }

    //GETTERS
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::entityToDTO)
                .toList();
    }

    public BookDTO getBookById(Long id) {
        //FIND AUTHOR IN DB
        var bookRepository = this.bookRepository.findById(id)
                .orElseThrow(() -> new BookByIdNotFoundException(id));

        return entityToDTO(bookRepository);
    }

    public List<BookDTO> getBooksAvailable() {
        return bookRepository.findAll().stream()
                .filter(Book::isAvailable)
                .map(this::entityToDTO)
                .toList();
    }

    public Double totalPriceBook() {
        return bookRepository.findAll().stream()
                .map(Book::getPrice)
                .reduce(0.0, Double::sum);
    }

    public List<BookDTO> getSearchBookByTitle(String title) {
        var byTitleContaining = this.bookRepository.findByTitleContaining(title);

        if (byTitleContaining.isEmpty()) {
            throw new BookByTitleNotFoundException(title);
        }

        return byTitleContaining.stream()
                .map(this::entityToDTO)
                .toList();
    }

    //DELETE
    public MessageResponse deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookByIdNotFoundException(id));

        bookRepository.delete(book);

        return new MessageResponse("Book with id " + id + " deleted");
    }


}
