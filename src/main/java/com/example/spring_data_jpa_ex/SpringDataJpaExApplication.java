package com.example.spring_data_jpa_ex;

import com.example.spring_data_jpa_ex.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SpringDataJpaExApplication.class, args);

        StudentRepo repo = context.getBean(StudentRepo.class);
        Student s1 = context.getBean(Student.class);
        Student s2 = context.getBean(Student.class);
        Student s3 = context.getBean(Student.class);
//
//        s1.setRollNo(101);
//        s1.setName("Ram");
//        s1.setMarks(75);
//
        s2.setRollNo(101);
        s2.setName("Mansi");
        s2.setMarks(80);

//        s3.setRollNo(101);
//        s3.setName("Sita");
//        s3.setMarks(78);
//
//        repo.save(s2);
//        repo.save(s3);
//
//
//        System.out.println(repo.findByName("Ravi"));
//        System.out.println(repo.findByMarksGraterThen(72));

        repo.save(s2);
        repo.delete(s2);


    }

}
