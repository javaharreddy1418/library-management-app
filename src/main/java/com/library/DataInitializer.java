package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepo;
    private final BookRepository bookRepo;

    public DataInitializer(AuthorRepository authorRepo, BookRepository bookRepo) {
        this.authorRepo = authorRepo;
        this.bookRepo = bookRepo;
    }

    @Override
    public void run(String... args) {
        // Only seed if tables are empty
        if (authorRepo.count() > 0) return;

        // ── 10 Authors ──────────────────────────────────────────────────────
        Author a1  = save(author("George Orwell",       "British",   1903));
        Author a2  = save(author("J.K. Rowling",        "British",   1965));
        Author a3  = save(author("Mark Twain",          "American",  1835));
        Author a4  = save(author("Jane Austen",         "British",   1775));
        Author a5  = save(author("Leo Tolstoy",         "Russian",   1828));
        Author a6  = save(author("Gabriel García Márquez","Colombian",1927));
        Author a7  = save(author("Haruki Murakami",     "Japanese",  1949));
        Author a8  = save(author("Toni Morrison",       "American",  1931));
        Author a9  = save(author("Ernest Hemingway",    "American",  1899));
        Author a10 = save(author("Fyodor Dostoevsky",   "Russian",   1821));

        // ── 10 Books ────────────────────────────────────────────────────────
        bookRepo.saveAll(List.of(
            book("1984",                         "Dystopian",   1949, "978-0451524935", a1),
            book("Harry Potter and the Sorcerer's Stone","Fantasy",1997,"978-0439708180",a2),
            book("Adventures of Huckleberry Finn","Adventure",  1884, "978-0486280615", a3),
            book("Pride and Prejudice",          "Romance",     1813, "978-0141439518", a4),
            book("War and Peace",                "Historical",  1869, "978-1400079988", a5),
            book("One Hundred Years of Solitude","Magical Realism",1967,"978-0060883287",a6),
            book("Norwegian Wood",               "Literary",    1987, "978-0375704024", a7),
            book("Beloved",                      "Historical",  1987, "978-1400033416", a8),
            book("The Old Man and the Sea",      "Literary",    1952, "978-0684801223", a9),
            book("Crime and Punishment",         "Psychological",1866,"978-0143107637", a10)
        ));

        System.out.println("✅ Sample data seeded: 10 authors, 10 books.");
    }

    private Author save(Author a) { return authorRepo.save(a); }

    private Author author(String name, String nationality, int birthYear) {
        Author a = new Author();
        a.setName(name);
        a.setNationality(nationality);
        a.setBirthYear(birthYear);
        return a;
    }

    private Book book(String title, String genre, int year, String isbn, Author author) {
        Book b = new Book();
        b.setTitle(title);
        b.setGenre(genre);
        b.setPublishedYear(year);
        b.setIsbn(isbn);
        b.setAuthor(author);
        return b;
    }
}
