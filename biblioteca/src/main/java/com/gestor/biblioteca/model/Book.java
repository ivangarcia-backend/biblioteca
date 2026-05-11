package com.gestor.bibliotecaPRO.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books")

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private boolean available;
    private double price;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;
}
