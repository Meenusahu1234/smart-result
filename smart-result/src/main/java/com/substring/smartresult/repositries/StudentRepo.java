package com.substring.smartresult.repositries;

import com.substring.smartresult.entities.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<student,String> {
    student findByRollNumber(String rollNumber);
}
