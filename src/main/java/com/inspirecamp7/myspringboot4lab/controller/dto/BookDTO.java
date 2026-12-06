package com.inspirecamp7.myspringboot4lab.controller.dto;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

public class BookDTO {

    // ===== 도서 생성 시 사용되는 DTO 요청 =====
    @Data //Getter, Setter, ToString, EqualsAndHashCode, RequiredArgsConstructor 합친 것
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {

        @NotBlank(message = "Title is required")
        private String title;

        @NotBlank(message = "Author name is required")
        @Size(max = 30, message = "Author name cannot exceed 30 characters")
        private String author;

        @NotBlank(message = "ISBN is required")
        private String isbn;

        @NotNull(message = "price is required")
        @PositiveOrZero(message = "The price must be greater than or equal to 0 won")
        private Integer price;

        @PastOrPresent(message = "Publish date must be in the past or present")
        private LocalDate publishDate;

        // DTO → Entity 변환
        public Book toEntity() {
            Book book = new Book();
            book.setTitle(this.title);
            book.setAuthor(this.author);
            book.setIsbn(this.isbn);
            book.setPrice(this.price);
            book.setPublishDate(this.publishDate);
            return book;
        }
    }//BookDTO.BookCreateRequest

    // ===== 도서 정보 업데이트 요청 =====
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {

        @PositiveOrZero(message = "The price must be greater than or equal to 0 won")
        private Integer price;

        private String title;

        @Size(max = 30, message = "Author name cannot exceed 30 characters")
        private String author;

        @PastOrPresent(message = "Publish date must be in the past or present")
        private LocalDate publishDate;
    }//BookDTO.BookUpdateRequest

    // ===== 도서 정보 응답 =====
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public static BookResponse from(Book book) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .publishDate(book.getPublishDate())
                    .build();
        }
    }//BookDTO.BookResponse


}