package com.example.Library_Management_Application.Repository;

import com.example.Library_Management_Application.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
