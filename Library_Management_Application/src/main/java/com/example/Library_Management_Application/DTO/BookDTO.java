package com.example.Library_Management_Application.DTO;

import lombok.Data;
@Data
public class BookDTO {

    private String title;
    private String author;
    private String isbn;
    private int quantity;
    private boolean isAvailable;


    public boolean getIsAvailable() {
        return isAvailable;
    }
}

