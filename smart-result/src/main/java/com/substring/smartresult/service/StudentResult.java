package com.substring.smartresult.service;

import com.substring.smartresult.entities.marks;
import com.substring.smartresult.entities.student;
import com.substring.smartresult.payload.MarksForm;
import com.substring.smartresult.payload.StudentForm;
import com.substring.smartresult.repositries.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class StudentResult {

    @Autowired
   private StudentRepo studentRepo;

public String save(StudentForm studentForm){
    student st = new student();
    st.setId(UUID.randomUUID().toString());
    st.setName(studentForm.getName());
    st.setRollNumber(studentForm.getRollNumber());
    st.setEmail(studentForm.getEmail());
    st.setGender(studentForm.getGender());
    st.setSchoolName(studentForm.getSchoolName());
    st.setDob(studentForm.getDob().atStartOfDay());


    List<marks> stdList = studentForm.getMarksList();
    List<marks> newstdList = new ArrayList<marks>();
    for(marks ms :stdList){
        marks mr = new marks();
        mr.setSubject(ms.getSubject());
        mr.setMark(ms.getMark());

        System.out.println("marks is :"+ms.getMark());
        System.out.println("=========================");
        mr.setMaxMarks(ms.getMaxMarks());
        mr.setRemark(ms.getRemark());
        System.out.println("remarks is :"+ms.getRemark());
        System.out.println("=========================");
        mr.setGrade(ms.getGrade());
        mr.setStudent(st);

        newstdList.add(mr);


    }
    st.setMarksList(newstdList);

    student std=studentRepo.save(st);

    System.out.println("saved sucessfully......" + std.getId()+" "+std.getMarksList());
    
    return std.getId();
}

public student getResultByRollnumber(String rollNumber){

    return studentRepo.findByRollNumber(rollNumber);
}

}
