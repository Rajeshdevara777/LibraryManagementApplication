package com.example.Library_Management_Application.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private String author;
    private String isbn;
    private int quantity;
    private boolean isAvailable;

    public boolean getIsAvailable() {
        return false;
    }

    public void setIsAvailable(boolean b) {
    }
}