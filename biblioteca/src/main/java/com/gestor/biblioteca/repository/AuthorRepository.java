package com.gestor.bibliotecaPRO.repository;

import com.gestor.bibliotecaPRO.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
