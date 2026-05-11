package com.gestor.bibliotecaPRO.service;

import com.gestor.bibliotecaPRO.dto.BookDTO;
import com.gestor.bibliotecaPRO.dto.request.BookRequest;
import com.gestor.bibliotecaPRO.dto.response.MessageResponse;
import com.gestor.bibliotecaPRO.exception.AuthorNotFoundException;
import com.gestor.bibliotecaPRO.exception.BookByIdNotFoundException;
import com.gestor.bibliotecaPRO.exception.BookByTitleNotFoundException;
import com.gestor.bibliotecaPRO.model.Author;
import com.gestor.bibliotecaPRO.model.Book;
import com.gestor.bibliotecaPRO.repository.AuthorRepository;
import com.gestor.bibliotecaPRO.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService service;

    @Test
    void shouldCreateBook() {

        BookRequest request = new BookRequest();
        request.setTitle("libro");
        request.setAuthorId(1L);
        request.setAvailable(true);
        request.setPrice(10.0);

        Author author = new Author();
        author.setId(1L);
        author.setName("autor");

        Book savedBook = Book.builder()
                .id(1L)
                .title("libro")
                .available(true)
                .price(10.0)
                .author(author)
                .build();

        when(authorRepository.findById(1L))
                .thenReturn(Optional.of(author));

        when(bookRepository.save(any(Book.class)))
                .thenReturn(savedBook);

        BookDTO result = service.createBook(request);

        assertEquals("libro", result.getTitle());
        assertEquals(1L, result.getAuthorId());
        assertEquals(10.0, result.getPrice());

        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void shouldThrowException_whenAuthorNotFound() {

        BookRequest request = new BookRequest();
        request.setAuthorId(99L);

        when(authorRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(AuthorNotFoundException.class,
                () -> service.createBook(request));
    }

    @Test
    void shouldReturnAllBooks() {

        Author author = new Author();
        author.setId(1L);
        author.setName("autor");

        Book book = Book.builder()
                .id(1L)
                .title("libro")
                .available(true)
                .price(10.0)
                .author(author)
                .build();

        when(bookRepository.findAll())
                .thenReturn(List.of(book));

        List<BookDTO> result = service.getAllBooks();

        assertEquals(1, result.size());
        assertEquals("libro", result.get(0).getTitle());
    }

    @Test
    void shouldReturnBookById() {

        Author author = new Author();
        author.setId(1L);
        author.setName("autor");

        Book book = Book.builder()
                .id(1L)
                .title("libro")
                .available(true)
                .price(10.0)
                .author(author)
                .build();

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        BookDTO result = service.getBookById(1L);

        assertEquals(1L, result.getId());
        assertEquals("libro", result.getTitle());
    }

    @Test
    void shouldThrowException_whenBookNotFound() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(BookByIdNotFoundException.class,
                () -> service.getBookById(1L));
    }

    @Test
    void shouldReturnOnlyAvailableBooks() {

        Author author = new Author();
        author.setId(1L);
        author.setName("autor");

        Book book1 = Book.builder()
                .id(1L)
                .title("libro1")
                .available(true)
                .price(10.0)
                .author(author)
                .build();

        Book book2 = Book.builder()
                .id(2L)
                .title("libro2")
                .available(false)
                .price(20.0)
                .author(author)
                .build();

        when(bookRepository.findAll())
                .thenReturn(List.of(book1, book2));

        List<BookDTO> result = service.getBooksAvailable();

        assertEquals(1, result.size());
        assertTrue(result.get(0).isAvailable());
    }

    @Test
    void shouldReturnTotalPrice() {

        Book book1 = Book.builder().price(10.0).build();
        Book book2 = Book.builder().price(20.0).build();

        when(bookRepository.findAll())
                .thenReturn(List.of(book1, book2));

        Double result = service.totalPriceBook();

        assertEquals(30.0, result);
    }

    @Test
    void shouldReturnBooksByTitle() {

        Author author = new Author();
        author.setId(1L);
        author.setName("autor");

        Book book = Book.builder()
                .id(1L)
                .title("libro")
                .available(true)
                .price(10.0)
                .author(author)
                .build();

        when(bookRepository.findByTitleContaining("libro"))
                .thenReturn(List.of(book));

        List<BookDTO> result = service.getSearchBookByTitle("libro");

        assertEquals(1, result.size());
    }

    @Test
    void shouldThrowException_whenSearchEmpty() {

        when(bookRepository.findByTitleContaining("xxx"))
                .thenReturn(List.of());

        assertThrows(BookByTitleNotFoundException.class,
                () -> service.getSearchBookByTitle("xxx"));
    }

    @Test
    void shouldDeleteBook() {

        Author author = new Author();
        author.setId(1L);
        author.setName("autor");

        Book book = Book.builder()
                .id(1L)
                .author(author)
                .build();

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        MessageResponse result = service.deleteBook(1L);

        assertEquals("Book with id 1 deleted", result.message());

        verify(bookRepository).delete(book);
    }

    @Test
    void shouldThrowException_whenDeleteNotFound() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(BookByIdNotFoundException.class,
                () -> service.deleteBook(1L));
    }
}
