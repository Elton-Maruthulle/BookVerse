package com.example.BookVerse.Controller;

import com.example.BookVerse.Entities.Book;
import com.example.BookVerse.Entities.Review;
import com.example.BookVerse.Repositories.BookRepository;
import com.example.BookVerse.Repositories.PublisherRepository;
import com.example.BookVerse.Repositories.ReviewRepository;
import com.example.BookVerse.Repositories.TagRepositories;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;
    private final ReviewRepository reviewRepository;
    private final TagRepositories tagRepositories;
    private final PublisherRepository publisherRepository;

    public BookController(BookRepository bookRepository, ReviewRepository reviewRepository, TagRepositories tagRepositories, PublisherRepository publisherRepository) {
        this.bookRepository = bookRepository;
        this.reviewRepository = reviewRepository;
        this.tagRepositories = tagRepositories;
        this.publisherRepository = publisherRepository;
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @PostMapping("/{bookId}/reviews")
    public Review createReview(@PathVariable Long bookId, @RequestBody Review review) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        review.setBook(book);
        return  reviewRepository.save(review);
    }
}
