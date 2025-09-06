package com.example.Library_Management_Application.Repository;

import com.example.Library_Management_Application.Entity.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRecordRepository extends JpaRepository<IssueRecord, Integer> {
}
