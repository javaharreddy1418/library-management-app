package com.library.entity;

// DTO to hold the result of the INNER JOIN query
public class BookAuthorDTO {

    private Long bookId;
    private String bookTitle;
    private String genre;
    private Integer publishedYear;
    private String isbn;
    private Long authorId;
    private String authorName;
    private String nationality;

    // JPQL constructor expression requires this exact constructor
    public BookAuthorDTO(Long bookId, String bookTitle, String genre,
                         Integer publishedYear, String isbn,
                         Long authorId, String authorName, String nationality) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.genre = genre;
        this.publishedYear = publishedYear;
        this.isbn = isbn;
        this.authorId = authorId;
        this.authorName = authorName;
        this.nationality = nationality;
    }

    public Long getBookId()          { return bookId; }
    public String getBookTitle()     { return bookTitle; }
    public String getGenre()         { return genre; }
    public Integer getPublishedYear(){ return publishedYear; }
    public String getIsbn()          { return isbn; }
    public Long getAuthorId()        { return authorId; }
    public String getAuthorName()    { return authorName; }
    public String getNationality()   { return nationality; }
}
