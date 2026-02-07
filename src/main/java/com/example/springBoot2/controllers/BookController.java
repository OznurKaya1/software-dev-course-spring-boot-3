package com.example.springBoot2.controllers;

import com.example.springBoot2.Repositories.BookRepository;
import com.example.springBoot2.models.Book;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookRepository bookRepository;
    public BookController(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }
    @GetMapping("/ListOfBooks")
    public List<Book>getAllItems(){
        return bookRepository.findAll();
    }
    @GetMapping("/{id}")
    public Book getItem(@PathVariable int id){
        return bookRepository.findById(id).orElse(null);
    }
    @PostMapping("/add")
    public Book addItem(@RequestBody Book book){
        return bookRepository.save(book);
    }
    @PutMapping("/{id}")
    public Book updateItem(@PathVariable int id , @RequestBody Book book){
           book.setId(id);
       return bookRepository.save(book);
}
@DeleteMapping("/{id}")
public void deleteById(@PathVariable int id){
    bookRepository.deleteById(id);
}

}
