package com.example.BookApplication.Controller;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Repository.BookRepository;
import com.example.BookApplication.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


@RestController
public class BookController {
   private final BookService bookService;

    @Autowired
    public BookController(BookService bookService){
        this.bookService=bookService;
    }


    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        Book savedBook=bookService.addBook(book);
        System.out.println(book);
        return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/getBookByName/{author}")
    public ResponseEntity<Book> getBookByName(@PathVariable("author") String name){
        Book fetched= bookService.getBookByName(name);
       return ResponseEntity.ok(fetched);
    }

    @PutMapping("/Update")
    public ResponseEntity<Book> updateBook(@RequestBody Book book){
         Book savedBook=bookService.updateBook(book);
         return ResponseEntity.ok(savedBook);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> deleteById(@PathVariable("id") Integer BookId){
        bookService.deleteBook(BookId);
        return ResponseEntity.ok().build();
    }



}