package com.milosh.books.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookDTO {
    private Long id;
    private String bookName;
    private String bookAuthor;
    private boolean available;
}
