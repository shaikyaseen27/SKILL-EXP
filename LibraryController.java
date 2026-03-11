package com.example.SkillExperiment6;

import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
public class LibraryController {

    String booknames[] = { "java", "dotnet", "react" };

    List<Book> booklist = new ArrayList<>();

    @GetMapping("/welcome")
    public String show() {
        return "Welcome to Spring Controller";
    }

    @GetMapping("/count")
    public int totalBooks() {
        return 100;
    }

    @GetMapping("/price")
    public double bookPrice() {
        return 1000.0;
    }

    @GetMapping("/books")
    public ResponseEntity<?> bookTitles() {
        List<String> titles = Arrays.asList(booknames);
        if (titles.isEmpty()) {
            return new ResponseEntity<>("No books available", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(titles, HttpStatus.OK);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<?> bookDetails(@PathVariable int id) {
        if (id < 0 || id >= booknames.length) {
            return new ResponseEntity<>(
                "Book not found for ID: " + id, HttpStatus.NOT_FOUND
            );
        }
        return new ResponseEntity<>("Book ID: " + id + ", Title: " + booknames[id], HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<?> display(@RequestParam String title) {
        if (title == null || title.isBlank()) {
            return new ResponseEntity<>("Please provide a title to search", HttpStatus.BAD_REQUEST);
        }
        List<String> results = Arrays.stream(booknames)
            .filter(b -> b.toLowerCase().contains(title.toLowerCase()))
            .toList();
        if (results.isEmpty()) {
            return new ResponseEntity<>("No books found for title: " + title, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(results, HttpStatus.OK);
    }

    @GetMapping("/author/{name}")
    public ResponseEntity<?> displayAuthor(@PathVariable String name) {
        if (name == null || name.isBlank()) {
            return new ResponseEntity<>("Author name is required", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>("The author name is " + name, HttpStatus.OK);
    }

    @PostMapping("/addbook")
    public ResponseEntity<?> addBook(@RequestBody Book b) {
        if (b.getTitle() == null || b.getTitle().isBlank()) {
            return new ResponseEntity<>("Book title is required", HttpStatus.BAD_REQUEST);
        }
        booklist.add(b);
        return new ResponseEntity<>(
            "Book added successfully: " + b.getTitle(), HttpStatus.CREATED
        );
    }

    @GetMapping("/booklist")
    public ResponseEntity<?> getBookList() {
        if (booklist.isEmpty()) {
            return new ResponseEntity<>("No books added yet", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(booklist, HttpStatus.OK);
    }
}
