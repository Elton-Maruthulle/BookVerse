package com.example.BookVerse.Repositories;

import com.example.BookVerse.Entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {}
