package com.example.BookVerse.Repositories;

import com.example.BookVerse.Entities.Book;
import com.example.BookVerse.Entities.Publisher;
import com.example.BookVerse.Entities.Review;
import com.example.BookVerse.Entities.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositories extends JpaRepository<Book, Long> {
}

