package com.gestor.bibliotecaPRO.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class BookDTO {

    @NotNull
    private Long id;

    private String title;

    @NotNull
    private Long authorId;

    private String authorName;
    private boolean available;
    private double price;
}
