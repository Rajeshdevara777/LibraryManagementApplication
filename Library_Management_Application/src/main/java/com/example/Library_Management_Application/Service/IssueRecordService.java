package com.example.Library_Management_Application.Service;

import com.example.Library_Management_Application.Entity.Book;
import com.example.Library_Management_Application.Entity.IssueRecord;
import com.example.Library_Management_Application.Entity.User;

import com.example.Library_Management_Application.Repository.BookRepository;
import com.example.Library_Management_Application.Repository.IssueRecordRepository;
import com.example.Library_Management_Application.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class IssueRecordService {

    @Autowired
    private IssueRecordRepository issueRecordRepo;
    @Autowired
    private BookRepository bookRepo;
    @Autowired
    private UserRepository userRepo;

    public IssueRecord issueTheBook(int bookId) {
        Book book=bookRepo.findById(bookId)
                .orElseThrow(()->new RuntimeException("Book not Found"));
        if(book.getQuantity()<=0 || !book.getIsAvailable()){
            throw new RuntimeException("Book is not Available");
        }
        String username= SecurityContextHolder.getContext().getAuthentication().getName();
        User user=userRepo.findByUsername(username)
                .orElseThrow(()->new RuntimeException("user not Found"));
        IssueRecord issueRecord=new IssueRecord();
        issueRecord.setIssueDate(LocalDate.now());
        issueRecord.setDueDate(LocalDate.now().plusDays(14));
        issueRecord.setIsReturned(false);
        issueRecord.setUser(user);
        issueRecord.setBook(book);

        book.setQuantity(book.getQuantity()-1);
        if(book.getQuantity()==0){
            book.setIsAvailable(false);
        }
        bookRepo.save(book);
        return issueRecordRepo.save(issueRecord);
    }

    public IssueRecord returnTheBook(int issueRecordId) {
        IssueRecord issueRecord=issueRecordRepo.findById(issueRecordId)
                .orElseThrow(()->new RuntimeException("Issue Record is Not Found"));
        if(issueRecord.getIsReturned()){
            throw new RuntimeException("Book is already returned");
        }
        Book book=issueRecord.getBook();
        book.setQuantity(book.getQuantity()+1);
        book.setIsAvailable(true);
        bookRepo.save(book);

        issueRecord.setReturnDate(LocalDate.now());
        issueRecord.setIsReturned(true);

        return issueRecordRepo.save(issueRecord);

    }
}
