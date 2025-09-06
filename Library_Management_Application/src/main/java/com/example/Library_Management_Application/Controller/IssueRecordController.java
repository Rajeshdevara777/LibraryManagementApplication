package com.example.Library_Management_Application.Controller;

import com.example.Library_Management_Application.Entity.IssueRecord;
import com.example.Library_Management_Application.Service.IssueRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class IssueRecordController {

    @Autowired
    private IssueRecordService issueRecordServ;

    @PostMapping("/issueTheBook")
    public IssueRecord issueTheBook(@PathVariable int bookId){

        return issueRecordServ.issueTheBook(bookId);
    }

    @PostMapping("/returnTheBook")
    public IssueRecord returnTheBook(@PathVariable int issueRecordId){
        return issueRecordServ.returnTheBook(issueRecordId);
    }
}

