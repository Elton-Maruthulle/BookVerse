package com.example.BookVerse.Repositories;

import com.example.BookVerse.Entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {}
