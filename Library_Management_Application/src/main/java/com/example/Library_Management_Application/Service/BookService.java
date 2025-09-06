package com.example.Library_Management_Application.Service;

import com.example.Library_Management_Application.DTO.BookDTO;
import com.example.Library_Management_Application.Entity.Book;
import com.example.Library_Management_Application.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BookService {

    @Autowired
    private BookRepository bookRepo;


    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }


    public Book getBookById(int id) {
        Book book=bookRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Book not Found"));
        return book;
    }

    public Book save(BookDTO bookDTO) {
        Book book=new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setIsAvailable(bookDTO.getIsAvailable());
        book.setQuantity(bookDTO.getQuantity());
        return bookRepo.save(book);
    }

    public Book updateBook(int id, BookDTO bookDTO) {
        Book oldBook=bookRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Book not Found"));
        oldBook.setTitle(bookDTO.getTitle());
        oldBook.setAuthor(bookDTO.getAuthor());
        oldBook.setIsbn(bookDTO.getIsbn());
        oldBook.setIsAvailable(bookDTO.getIsAvailable());
        oldBook.setQuantity(bookDTO.getQuantity());
        return bookRepo.save(oldBook);
    }


    public void deleteBookById(int id) {
        bookRepo.deleteById(id);
    }


}

