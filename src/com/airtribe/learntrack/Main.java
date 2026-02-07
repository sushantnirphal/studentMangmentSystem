package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws EntityNotFoundException {

        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        boolean appRunning = true;

        while (appRunning) {
//            System.out.println(MenuOptions.MENU_TITLE);
            System.out.println(MenuOptions.ADD_STUDENT + ". Add Student");
            System.out.println(MenuOptions.LIST_STUDENTS + ". List Students");
            System.out.println(MenuOptions.ADD_COURSE + ". Add Course");
            System.out.println(MenuOptions.LIST_COURSES + ". List Courses");
            System.out.println(MenuOptions.ENROLL + ". Enroll Student");
            System.out.println(MenuOptions.LIST_ENROLLMENTS + ". List Enrollments");
            System.out.println(MenuOptions.EXIT + ". Exit");

            System.out.print("Select > ");
            int choice = sc.nextInt();

            switch (choice) {

                case MenuOptions.ADD_STUDENT:
                    System.out.print("Enter student name: ");
                    String sName = sc.next();
                    if (!InputValidator.isNameValid(sName)) {
                        System.out.println("Invalid name!");
                        break;
                    }
                    int stId = IdGenerator.generateStudentId();
                    studentService.addStudent(new Student(stId, sName));
                    System.out.println("Student added!");
                    break;

                case MenuOptions.LIST_STUDENTS:
                    studentService.getAllStudents().forEach(System.out::println);
                    break;

                case MenuOptions.ADD_COURSE:
                    System.out.print("Enter course name: ");
                    String cName = sc.next();
                    int cId = IdGenerator.generateCourseId();
                    courseService.addCourse(new Course(cId, cName));
                    System.out.println("Course added!");
                    break;

                case MenuOptions.LIST_COURSES:
                    courseService.getAllCourses().forEach(System.out::println);
                    break;

                case MenuOptions.ENROLL:
                    System.out.print("Enter student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter course ID: ");
                    int cid = sc.nextInt();
                    enrollmentService.enroll(
                            studentService.getStudentById(sid),
                            courseService.getCourseById(cid)
                    );
                    System.out.println("Enrollment successful!");
                    break;

                case MenuOptions.LIST_ENROLLMENTS:
                    enrollmentService.getAllEnrollments().forEach(System.out::println);
                    break;

                case MenuOptions.EXIT:
                    appRunning = false;
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        System.out.println("Application closed.");
        sc.close();
    }
}
