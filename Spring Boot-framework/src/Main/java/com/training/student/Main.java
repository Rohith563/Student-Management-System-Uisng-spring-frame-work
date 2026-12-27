package com.training.student;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {
            StudentService service = context.getBean(StudentService.class);

            service.registerStudent(new Student(1, "Aarav Kumar", "aarav@example.com", "Java", 21));
            service.registerStudent(new Student(2, "Meera Rao", "meera@example.com", "Angular", 20));
            service.registerStudent(new Student(3, "Ishaan Das", "ishaan@example.com", "Python", 22));

            System.out.println("ALL STUDENTS");
            service.getAllStudents().forEach(System.out::println);

            System.out.println("\nSEARCH STUDENT ID 2");
            System.out.println(service.getStudent(2));

            System.out.println("\nUPDATE STUDENT ID 2");
            service.updateStudent(new Student(2, "Meera Rao", "meera@example.com", "Spring", 20));
            System.out.println(service.getStudent(2));

            System.out.println("\nDELETE STUDENT ID 1: " + service.deleteStudent(1));
            System.out.println("\nFINAL STUDENT LIST");
            service.getAllStudents().forEach(System.out::println);
        }
    }
}
