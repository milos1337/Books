package com.milosh.books.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookDTO {
    private Long id;

    @NotBlank(message =  "Name cannot be null or whitespace")
    private String bookName;

    @NotBlank(message = "Author of the book cannot be null or whitespace")
    private String bookAuthor;

    private boolean available;
}
