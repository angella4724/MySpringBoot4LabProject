package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
// 인터페이스만으로 Spring Data JPA가 구현 객체를 자동으로 만들어 준다.
public interface BookRepository extends JpaRepository<Book, Long> {
    public Optional<Book> findByIsbn(String isbn);
    public List<Book> findByAuthor(String author);
    boolean existsByIsbn(String isbn);
}