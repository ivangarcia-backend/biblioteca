package com.gestor.bibliotecaPRO.repository;

import com.gestor.bibliotecaPRO.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByTitleContaining(String title);
}
