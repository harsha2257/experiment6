package com.klu.springmvc;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1️⃣ /welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System!";
    }

    // 2️⃣ /count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3️⃣ /price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4️⃣ /books (titles)
    @GetMapping("/books")
    public List<String> books() {
        return Arrays.asList("Java Basics", "Spring Boot Guide", "Data Structures");
    }

    // 5️⃣ /books/{id}
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        return new Book(id, "Sample Book", "Unknown Author", 299.99);
    }

    // 6️⃣ /search?title=
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching book with title: " + title;
    }

    // 7️⃣ /author/{name}
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by: " + name;
    }

    // 8️⃣ POST /addbook
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book Added Successfully!";
    }

    // 9️⃣ /viewbooks
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
