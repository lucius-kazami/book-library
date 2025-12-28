package com.example.booklibrary.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is mandatory")
    @Size(min = 1, max = 200, message = "Title must be between 1 and 200 characters")
    private String title;

    @NotBlank(message = "Author is mandatory")
    @Size(min = 2, max = 100, message = "Author name must be between 2 and 100 characters")
    private String author;

    @NotNull(message = "Publication year is mandatory")
    @Min(value = 1000, message = "Publication year must be at least 1000")
    @Max(value = 2100, message = "Publication year cannot be in the far future")
    private Integer publicationYear;

    @NotBlank(message = "ISBN is mandatory")
    @Pattern(regexp = "^[0-9]{10,13}$", message = "ISBN must be 10-13 digits")
    private String isbn;

    @Size(max = 100, message = "Genre must not exceed 100 characters")
    private String genre;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    private LocalDate updatedAt;

    public Book() {
        this.createdAt = LocalDate.now();
        this.updatedAt = LocalDate.now();
    }

    public Book(String title, String author, Integer publicationYear, String isbn, String genre) {
        this();
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.isbn = isbn;
        this.genre = genre;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = LocalDate.now();
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) {
        this.author = author;
        this.updatedAt = LocalDate.now();
    }

    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
        this.updatedAt = LocalDate.now();
    }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
        this.updatedAt = LocalDate.now();
    }

    public String getGenre() { return genre; }
    public void setGenre(String genre) {
        this.genre = genre;
        this.updatedAt = LocalDate.now();
    }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public LocalDate getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDate updatedAt) { this.updatedAt = updatedAt; }
}