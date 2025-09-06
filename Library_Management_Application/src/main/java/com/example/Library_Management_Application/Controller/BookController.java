package com.example.Library_Management_Application.Controller;

import com.example.Library_Management_Application.DTO.BookDTO;
import com.example.Library_Management_Application.Entity.Book;
import com.example.Library_Management_Application.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class BookController {

    @Autowired
    private BookService bookServ;

    @PostMapping("/addBook")
    @PreAuthorize("hasRole('Admin')")
    public Book addBook(@RequestBody BookDTO bookDTO){
        return bookServ.save(bookDTO);
    }
    @GetMapping("/getAllBooks")
    public List<Book> getAllBooks(){
        return bookServ.getAllBooks();
    }
    @GetMapping("/getBookById/{id}")
    public Book getBookById(@PathVariable int id){
        return bookServ.getBookById(id);
    }
    @PutMapping("/updateBook/{id}")
    @PreAuthorize("hasRole('Admin')")
    public Book updateBook(@PathVariable int id,@RequestBody BookDTO bookDTO){
        return bookServ.updateBook(id,bookDTO);
    }
    @DeleteMapping("/deleteBook/{id}")
    @PreAuthorize("hasRole('Admin')")
    public void deleteBook(@PathVariable int id ){
        bookServ.deleteBookById(id);
    }
}

