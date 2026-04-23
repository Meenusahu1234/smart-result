package com.substring.smartresult.Controller;

import com.substring.smartresult.entities.marks;
import com.substring.smartresult.entities.student;
import com.substring.smartresult.payload.MarksForm;
import com.substring.smartresult.payload.StudentForm;
import com.substring.smartresult.service.StudentResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.error.Mark;

import java.util.List;

@Controller
@RequestMapping("/result")
public class ResultController {

    @Autowired
    private StudentResult studentResult;
    @RequestMapping("/rollnumberInput")
public String vewresult(){

        System.out.println("welcom to view pages");

    return "view_result";
}
@GetMapping("/view")
public String getResult(){

        return "Result_data";
}

@GetMapping("/add")
    public String Addresult(Model model){
model.addAttribute("StudentForm",new StudentForm());
        return "Add_result";
}

@RequestMapping (value = "/process-form", method = RequestMethod.POST)
public String saveResult(@ModelAttribute StudentForm studentForm){
//    System.out.println(studentForm.getMarksList().size());
//
    System.out.println("name is :"+studentForm.getName());


    List<marks> list = studentForm.getMarksList();



    String std1 = studentResult.save(studentForm);
    return "result_success";
}

@PostMapping("/view_data")
public String viewData(@RequestParam ("rollNumber") String rollNumber,Model model){
    System.out.println("roll number is"+rollNumber);

     student st =studentResult.getResultByRollnumber( rollNumber);

   if(st==null){
       System.out.println("student not found!");

       return "Error_page";
   }
     else {

         double totalMarks = 0;
         double totalMaxMarks = 0;

         int tem = 0;

         for( marks marks : st.getMarksList() ){
             totalMarks +=marks.getMark();
             totalMaxMarks += marks.getMaxMarks();
             tem++;
         }

         double per = totalMarks/tem;

         model.addAttribute("totalMarks" , totalMarks);
          model.addAttribute("totalMaxMarks",totalMaxMarks);
       String formattedPer = String.format("%.2f", per);
       model.addAttribute("per", formattedPer); // send as formatted String


       model.addAttribute("student",st);
         model.addAttribute("marks",st.getMarksList());

         String grade = "f";

         String Remark=null;

         if (per>=75&&per<=100){
             grade="A+";
             Remark= "Excellent";
         }
         else if (per>=60&&per<75) {
             grade="A";
             Remark= "VERY GOOD";
         }


         else if (per>=50&&per<60) {
             grade="B";
             Remark= "GOOD";
         }

         else {
             grade="C";
             Remark= "BAD";
         }

         model.addAttribute("grade",grade);
         model.addAttribute("remark",Remark);



       return "Result_data";
   }


}
}
